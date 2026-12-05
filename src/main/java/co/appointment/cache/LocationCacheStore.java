package co.appointment.cache;

import co.appointment.persistence.CityEntity;
import co.appointment.persistence.CityRepository;
import co.appointment.persistence.ProvinceEntity;
import co.appointment.persistence.ProvinceRepository;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LocationCacheStore {
    private final ProvinceRepository provinceRepository;
    private final CityRepository cityRepository;

    @Cacheable(cacheNames = "provinces", key = "'all'")
    public Map<UUID, ProvinceEntity> getAllProvinces() {
        return StreamSupport.stream(provinceRepository.findAll().spliterator(), false)
                .collect(Collectors.toUnmodifiableMap(ProvinceEntity::getId, Function.identity()));
    }

    @Cacheable(cacheNames = "cities", key = "'all'")
    public Map<UUID, CityEntity> getAllCities() {
        return StreamSupport.stream(cityRepository.findAll().spliterator(), false)
                .collect(Collectors.toUnmodifiableMap(CityEntity::getId, Function.identity()));
    }

    @CacheEvict(
            cacheNames = {"provinces", "cities"},
            allEntries = true)
    public void evictAll() {
        // Clears cached maps when reference data is updated
    }
}
