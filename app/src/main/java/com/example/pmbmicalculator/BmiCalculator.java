package com.example.pmbmicalculator;

final class BmiCalculator {

    enum Category {
        UNDERWEIGHT,
        HEALTHY_WEIGHT,
        OVERWEIGHT,
        OBESITY_CLASS_I,
        OBESITY_CLASS_II,
        OBESITY_CLASS_III
    }

    private BmiCalculator() {
    }

    static double calculate(double weightKg, double heightCm) {
        requirePositiveFinite(weightKg, "Weight");
        requirePositiveFinite(heightCm, "Height");

        double heightMeters = heightCm / 100.0;
        double result = weightKg / (heightMeters * heightMeters);
        requirePositiveFinite(result, "BMI");
        return result;
    }

    static Category categoryFor(double bmi) {
        requirePositiveFinite(bmi, "BMI");

        if (bmi < 18.5) {
            return Category.UNDERWEIGHT;
        }
        if (bmi < 25.0) {
            return Category.HEALTHY_WEIGHT;
        }
        if (bmi < 30.0) {
            return Category.OVERWEIGHT;
        }
        if (bmi < 35.0) {
            return Category.OBESITY_CLASS_I;
        }
        if (bmi < 40.0) {
            return Category.OBESITY_CLASS_II;
        }
        return Category.OBESITY_CLASS_III;
    }

    private static void requirePositiveFinite(double value, String name) {
        if (value <= 0 || Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException(name + " must be a positive finite number");
        }
    }
}
