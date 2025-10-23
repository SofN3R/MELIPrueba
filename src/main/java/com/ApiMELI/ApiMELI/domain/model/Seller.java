package com.ApiMELI.ApiMELI.domain.model;

import com.ApiMELI.ApiMELI.domain.VO.Location;
import com.ApiMELI.ApiMELI.domain.VO.Rating;

import java.util.Objects;
import java.util.UUID;

public final class Seller {
    private final UUID id;
    private final String displayName;
    private final int totalSales;
    private final Location location;
    private final Rating sellerRating;
    private String distinction;


    public Seller(UUID id, String displayName, int totalSales, Location location, Rating sellerRating, String distinction) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.displayName = Objects.requireNonNull(displayName, "displayName must not be null");
        this.totalSales = totalSales;
        this.location = location;
        this.sellerRating = sellerRating;
        this.distinction = distinction;
    }

    public UUID getId() { return id; }
    public String getDisplayName() { return displayName; }
    public int getTotalSales() { return totalSales; }
    public Location getLocation() { return location; }
    public Rating getSellerRating() { return sellerRating; }

    public String getDistinction() {
        int sellerRatingValue = sellerRating.getRatingValue();
        if( sellerRatingValue >= 3.0 ){
            this.distinction = "MercadoLíder Silver";
        } else if ( sellerRatingValue >= 4.0 ) {
            this.distinction = "MercadoLíder Gold";
        } else if ( sellerRatingValue >= 4.7 ) {
            this.distinction = "MercadoLíder Platinum";
        }
        return distinction;
    }


}
