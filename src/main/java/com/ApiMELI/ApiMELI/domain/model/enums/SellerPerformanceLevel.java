package com.ApiMELI.ApiMELI.domain.model.enums;

public enum SellerPerformanceLevel {
    NONE, FIVE_K, TEN_K, FIFTEEN_K;

    public static SellerPerformanceLevel fromTotalSales(int totalSales) {
        if (totalSales >= 15_000) return FIFTEEN_K;
        if (totalSales >= 10_000) return TEN_K;
        if (totalSales >= 5_000)  return FIVE_K;
        return NONE;
    }

    public String toString() {
        return this.name().toLowerCase();
    }
}
