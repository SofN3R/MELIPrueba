package com.ApiMELI.ApiMELI.domain.vo;

import com.ApiMELI.ApiMELI.domain.VO.Rating;
import com.ApiMELI.ApiMELI.domain.exception.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RatingTest {

    @Test
    void constructs_withValidValues() {
        Rating r = new Rating(4.5, 100, 5);
        assertEquals(4.5, r.getAverage());
        assertEquals(100, r.getCount());
        assertEquals(5, r.getRatingValue());
    }

    @Test
    void average_bounds_areClampedToRange() {
        // el constructor no lanza excepciones: clamp a 0..5
        assertEquals(0.0, new Rating(-0.1, 10, 3).getAverage());
        assertEquals(5.0, new Rating(5.0, 10, 3).getAverage());
    }

    @Test
    void totalCount_cannotBeNegative_onGetter() {
        assertThrows(ValidationException.class,
                () -> new Rating(4.0, -1, 5).getCount());
    }

    @Test
    void ratingValue_mustBeBetween0and5_onGetter() {
        assertThrows(ValidationException.class,
                () -> new Rating(3.0, 1, -1).getRatingValue());
        assertThrows(ValidationException.class,
                () -> new Rating(3.0, 1, 6).getRatingValue());
    }
}