package com.ApiMELI.ApiMELI.domain.VO;


import com.ApiMELI.ApiMELI.domain.exception.ValidationException;

public final class Rating {
    private final double average; // 0.0 - 5.0
    private final int count;
    private final int ratingValue;

    public Rating(double average, int count, int ratingValue) {
        this.average = average < 0.0 || average > 5.0 ? 0.0 : average;
        this.count = count;
        this.ratingValue = ratingValue;
    }

    public double getAverage() { return average; }
    public int getCount() {
        if (count < 0) {
            throw new ValidationException("Invalid count, must be greater than 0");
        }
        return count;
    }
    public int getRatingValue() {
        if (ratingValue < 0 || ratingValue > 5) {
            throw new ValidationException("Invalid rating value.");
        }
        return ratingValue;
    }


}
