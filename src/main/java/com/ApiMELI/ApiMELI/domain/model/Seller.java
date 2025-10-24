package com.ApiMELI.ApiMELI.domain.model;

import com.ApiMELI.ApiMELI.domain.VO.Location;
import com.ApiMELI.ApiMELI.domain.VO.Rating;

import java.util.Objects;
import java.util.UUID;

public final class Seller {
    private final UUID id;
    private final String name;
    private final int totalSales;
    private final Location location;
    private final Rating sellerRating;
    private String distinction;


    public Seller(UUID id, String name, int totalSales, Location location, Rating sellerRating, String distinction) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.name = Objects.requireNonNull(name, "displayName must not be null");
        this.totalSales = totalSales;
        this.location = location;
        this.sellerRating = sellerRating;
        this.distinction = distinction;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public int getTotalSales() { return totalSales; }
    public Location getLocation() { return location; }
    public Rating getSellerRating() { return sellerRating; }

    public String getDistinction() {
        double sellerRatingValue = sellerRating.getAverage();
        if( sellerRatingValue >= 3.0 && sellerRatingValue < 3.5 ){
            this.distinction = "MercadoLíder Silver";
        } else if ( sellerRatingValue >= 3.6 && sellerRatingValue < 4.5 ) {
            this.distinction = "MercadoLíder Gold";
        } else if ( sellerRatingValue >= 4.6 ) {
            this.distinction = "MercadoLíder Platinum";
        }
        return distinction;
    }


}
