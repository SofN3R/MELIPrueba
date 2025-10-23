package com.ApiMELI.ApiMELI.domain.VO;

import com.ApiMELI.ApiMELI.domain.model.Item;

public final class GeneralAttributes {
    private final String brand;
    private final String color;
    private final String model;

    public GeneralAttributes(String brand, String color, String model) {
        this.brand = brand;
        this.color = color;
        this.model = model;
    }

    public String getBrand() { return brand; }
    public String getColor() { return color; }
    public String getModel() { return model; }





    @Override
    public String toString() {
        return "GeneralAttributes{" +
                "brand='" + brand + '\'' +
                ", color='" + color + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
