package co.appointment.service;

import co.appointment.persistence.CityEntity;
import co.appointment.persistence.CityRepository;
import co.appointment.persistence.ProvinceEntity;
import co.appointment.persistence.ProvinceRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocationLookupService {
    private final ProvinceRepository provinceRepository;
    private final CityRepository cityRepository;

    @Cacheable(value = "provinces", key = "#provinceId", unless = "#result == null")
    public ProvinceEntity findProvince(final String provinceId) {
        return provinceRepository.findById(UUID.fromString(provinceId)).orElse(null);
    }

    @Cacheable(value = "cities", key = "cityId", unless = "#result == null")
    public CityEntity findCity(final String cityId) {
        return cityRepository.findById(UUID.fromString(cityId)).orElse(null);
    }
}
