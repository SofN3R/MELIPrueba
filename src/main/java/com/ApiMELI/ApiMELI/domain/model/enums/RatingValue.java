package com.ApiMELI.ApiMELI.domain.model.enums;

public enum RatingValue {
    ONE(1), TWO(2), THREE(3), FOUR(4), FIVE(5);
    private final int value;
    RatingValue(int value){ this.value = value; }
    public int getValue(){ return value; }
}
