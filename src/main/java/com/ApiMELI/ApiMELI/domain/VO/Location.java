package com.ApiMELI.ApiMELI.domain.VO;

import java.util.Objects;

public final class Location {

    private final String country;
    private final String region;
    private final String city;
    private final String address;


    public Location(String country, String region, String city, String address) {
        this.country = Objects.requireNonNull(country, "country must not be null");
        this.region  = region;
        this.city    = city;
        this.address = address;
    }

    public String getCountry() { return country; }
    public String getRegion() { return region; }
    public String getCity() { return city; }

    public String getAddress() { return address; }

}
