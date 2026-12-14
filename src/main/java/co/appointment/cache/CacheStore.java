package co.appointment.cache;

import co.appointment.persistence.CityEntity;
import co.appointment.persistence.CityRepository;
import co.appointment.persistence.ProvinceEntity;
import co.appointment.persistence.ProvinceRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CacheStore {

    private final ProvinceRepository provinceRepository;
    private final CityRepository cityRepository;

    @Cacheable(cacheNames = "provinces", key = "#provinceId", unless = "#result == null")
    public ProvinceEntity getProvinceById(final UUID provinceId) {
        return provinceRepository.findById(provinceId).orElse(null);
    }

    @Cacheable(cacheNames = "cities", key = "#cityId", unless = "#result == null")
    public CityEntity getCityById(final UUID cityId) {
        return cityRepository.findById(cityId).orElse(null);
    }

    @CacheEvict(
            cacheNames = {"provinces", "cities"},
            allEntries = true)
    public void evictAll() {
        // Clears cached maps when reference data is updated
    }
}
