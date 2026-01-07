package com.duc.restaurant.services;

import com.duc.restaurant.domain.GeoLocation;
import com.duc.restaurant.domain.entities.Address;

public interface GeoLocationService {
    GeoLocation geoLocate(Address address);
}
