package co.appointment.service;

import co.appointment.dto.BranchDto;
import co.appointment.mapper.BranchMapper;
import co.appointment.payload.request.CreateBranchRequest;
import co.appointment.payload.request.UpdateBranchRequest;
import co.appointment.persistence.BranchEntity;
import co.appointment.persistence.BranchRepository;
import co.appointment.persistence.CityEntity;
import co.appointment.persistence.CityRepository;
import co.appointment.persistence.ProvinceEntity;
import co.appointment.persistence.ProvinceRepository;
import co.appointment.shared.dto.ServiceResponseDto;
import co.appointment.shared.exception.ServiceException;
import co.appointment.shared.util.SharedObjectUtils;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
@Slf4j
public class BranchService {

    private final BranchRepository branchRepository;
    private final BranchMapper branchMapper;

    // Read this from cache
    private final LocationLookupService locationLookupService;
    private final ProvinceRepository provinceRepository;
    private final CityRepository cityRepository;

    public List<BranchDto> getBranches(final UUID provinceId, final UUID cityId, final UUID xCorrelationId) {

        List<BranchEntity> branches = branchRepository.findAllByProvinceIdAndCityId(provinceId, cityId);

        if (branches.isEmpty()) {
            throw new ServiceException(HttpStatus.NO_CONTENT);
        }

        return branches.stream().map(branchMapper::mapToDto).toList();
    }

    public Page<BranchDto> getPagedBranches(
            final int page, final int pageSize, final String searchTerm, final UUID xCorrelationId) {

        Pageable pageable = SharedObjectUtils.getPageable(page, pageSize, Sort.by(Sort.Direction.ASC, "name"));
        Page<BranchEntity> paginatedBranches;
        if (StringUtils.hasText(searchTerm)) {
            paginatedBranches = branchRepository.findByNameContainingIgnoreCase(searchTerm, pageable);
        } else {
            paginatedBranches = branchRepository.findAll(pageable);
        }
        List<BranchDto> branches = paginatedBranches.getContent().stream()
                .map(branchMapper::mapToDto)
                .toList();
        if (branches.isEmpty()) {
            throw new ServiceException(HttpStatus.NO_CONTENT);
        }
        return new PageImpl<>(branches, pageable, paginatedBranches.getTotalElements());
    }

    public Optional<BranchDto> getBranchById(final UUID id, final UUID xCorrelationId) {
        Optional<BranchEntity> optionalBranch = branchRepository.findById(id);
        if (optionalBranch.isEmpty()) {
            throw new ServiceException(HttpStatus.NO_CONTENT);
        }
        return Optional.of(branchMapper.mapToDto(optionalBranch.get()));
    }

    public ServiceResponseDto createBranch(final CreateBranchRequest branchRequest, final UUID xCorrelationId) {

        ProvinceEntity province =
                validateProvince(branchRequest.getPhysicalAddress().getProvinceId(), xCorrelationId);
        validateCity(branchRequest.getPhysicalAddress().getCityId(), province, xCorrelationId);

        branchRepository.save(branchMapper.mapToEntity(branchRequest));

        return ServiceResponseDto.builder()
                .success(true)
                .correlationId(xCorrelationId)
                .build();
    }

    public ServiceResponseDto updateBranch(
            final UUID id, final UpdateBranchRequest branchRequest, final UUID xCorrelationId) {

        ProvinceEntity province =
                validateProvince(branchRequest.getPhysicalAddress().getProvinceId(), xCorrelationId);
        validateCity(branchRequest.getPhysicalAddress().getCityId(), province, xCorrelationId);

        BranchEntity existingBranch =
                branchRepository.findById(id).orElseThrow(() -> new ServiceException(HttpStatus.NO_CONTENT));

        branchMapper.updateEntityFromRequest(branchRequest, existingBranch);

        if (log.isTraceEnabled()) {
            log.trace("Branch updated=[{}]", existingBranch);
        }
        branchRepository.save(existingBranch);

        return ServiceResponseDto.builder()
                .success(true)
                .correlationId(xCorrelationId)
                .build();
    }

    public ServiceResponseDto deleteBranch(final UUID id, final UUID xCorrelationId) {
        Optional<BranchEntity> optionalBranch = branchRepository.findById(id);
        if (optionalBranch.isEmpty()) {
            throw new ServiceException(HttpStatus.NO_CONTENT);
        }
        branchRepository.delete(optionalBranch.get());
        return ServiceResponseDto.builder()
                .success(true)
                .correlationId(xCorrelationId)
                .build();
    }

    private ProvinceEntity validateProvince(final String provinceId, final UUID xCorrelationId) {
        ProvinceEntity province = locationLookupService.findProvince(provinceId);
        if (province == null) {
            throw new ServiceException(
                    HttpStatus.BAD_REQUEST,
                    ServiceResponseDto.builder()
                            .success(false)
                            .correlationId(xCorrelationId)
                            .responseMessage("No province exists in reference data with id=[%s]".formatted(provinceId))
                            .build());
        }
        return province;
    }

    private void validateCity(final String cityId, final ProvinceEntity province, final UUID xCorrelationId) {
        CityEntity city = locationLookupService.findCity(cityId);
        if (city == null) {
            throw new ServiceException(
                    HttpStatus.BAD_REQUEST,
                    ServiceResponseDto.builder()
                            .success(false)
                            .responseMessage("No city exists with id=[%s] from reference data".formatted(cityId))
                            .correlationId(xCorrelationId)
                            .build());
        }
        if (city.getProvinceId() != province.getId()) {
            throw new ServiceException(
                    HttpStatus.BAD_REQUEST,
                    ServiceResponseDto.builder()
                            .success(false)
                            .responseMessage("City Id does not belong to the specified province Id")
                            .correlationId(xCorrelationId)
                            .build());
        }
    }
}
