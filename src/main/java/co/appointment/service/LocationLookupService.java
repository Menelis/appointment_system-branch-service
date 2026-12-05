package co.appointment.service;

import co.appointment.cache.LocationCacheStore;
import co.appointment.persistence.CityEntity;
import co.appointment.persistence.ProvinceEntity;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocationLookupService {

    private final LocationCacheStore locationCacheStore;

    public ProvinceEntity findProvince(final String provinceId) {
        return locationCacheStore.getAllProvinces().get(UUID.fromString(provinceId));
    }

    public CityEntity findCity(final String cityId) {
        return locationCacheStore.getAllCities().get(UUID.fromString(cityId));
    }
}
