package com.ApiMELI.ApiMELI.domain.VO;

import java.time.LocalDate;

public final class DeliveryInfo {
    private final LocalDate estimatedDate;
    private final Money shippingCost;
    private final Money importCost;

    public DeliveryInfo(LocalDate estimatedDate, Money shippingCost, Money importCost) {
        this.estimatedDate = estimatedDate;
        this.shippingCost = shippingCost;
        this.importCost = importCost;
    }

    public LocalDate getEstimatedDate() { return estimatedDate; }
    public Money getShippingCost() { return shippingCost; }
    public Money getImportCost() { return importCost; }
}
