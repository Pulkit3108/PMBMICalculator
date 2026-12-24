package com.example.pmbmicalculator;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BmiCalculatorTest {

    @Test
    public void calculateUsesKilogramsAndCentimeters() {
        assertEquals(22.86, BmiCalculator.calculate(70.0, 175.0), 0.01);
    }

    @Test
    public void categoryBoundariesMatchAdultBmiRanges() {
        assertEquals(BmiCalculator.Category.UNDERWEIGHT, BmiCalculator.categoryFor(18.49));
        assertEquals(BmiCalculator.Category.HEALTHY_WEIGHT, BmiCalculator.categoryFor(18.5));
        assertEquals(BmiCalculator.Category.HEALTHY_WEIGHT, BmiCalculator.categoryFor(24.99));
        assertEquals(BmiCalculator.Category.OVERWEIGHT, BmiCalculator.categoryFor(25.0));
        assertEquals(BmiCalculator.Category.OVERWEIGHT, BmiCalculator.categoryFor(29.99));
        assertEquals(BmiCalculator.Category.OBESITY_CLASS_I, BmiCalculator.categoryFor(30.0));
        assertEquals(BmiCalculator.Category.OBESITY_CLASS_II, BmiCalculator.categoryFor(35.0));
        assertEquals(BmiCalculator.Category.OBESITY_CLASS_III, BmiCalculator.categoryFor(40.0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void calculateRejectsZeroHeight() {
        BmiCalculator.calculate(70.0, 0.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calculateRejectsNonFiniteWeight() {
        BmiCalculator.calculate(Double.POSITIVE_INFINITY, 175.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void categoryRejectsNonPositiveBmi() {
        BmiCalculator.categoryFor(0.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsOverflowFromSmallHeight() {
        BmiCalculator.calculate(70, Double.MIN_VALUE);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsUnderflowFromLargeHeight() {
        BmiCalculator.calculate(70, Double.MAX_VALUE);
    }
}
