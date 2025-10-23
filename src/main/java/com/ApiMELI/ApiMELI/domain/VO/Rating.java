package com.ApiMELI.ApiMELI.domain.VO;


public final class Rating {
    private final double average; // 0.0 - 5.0
    private final int count;
    private final int ratingValue;

    public Rating(double average, int count, int ratingValue) {
        this.average = average < 0.0 || average > 5.0 ? 0.0 : average;
        this.count = Math.max(count, 0);

        this.ratingValue = ratingValue;
    }

    public double getAverage() { return average; }
    public int getCount() { return count; }
    public int getRatingValue() { return ratingValue; }
}
