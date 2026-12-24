package com.example.pmbmicalculator;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText height;
    private EditText weight;
    private TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        height = findViewById(R.id.height);
        weight = findViewById(R.id.weight);
        result = findViewById(R.id.result);
    }

    public void calculateBMI(View view) {
        Double heightCm = readPositiveNumber(height, R.string.invalid_height);
        Double weightKg = readPositiveNumber(weight, R.string.invalid_weight);

        if (heightCm == null || weightKg == null) {
            result.setText("");
            return;
        }

        double bmi;
        try {
            bmi = BmiCalculator.calculate(weightKg, heightCm);
        } catch (IllegalArgumentException invalidMeasurement) {
            result.setText(R.string.invalid_measurements);
            return;
        }
        int categoryLabel = categoryLabel(BmiCalculator.categoryFor(bmi));
        result.setText(getString(
                R.string.bmi_result,
                bmi,
                getString(categoryLabel)
        ));
    }

    private Double readPositiveNumber(EditText input, int errorMessage) {
        String value = input.getText().toString().trim();
        if (value.isEmpty()) {
            input.setError(getString(errorMessage));
            return null;
        }

        try {
            double parsedValue = Double.parseDouble(value);
            if (parsedValue <= 0 || Double.isNaN(parsedValue) || Double.isInfinite(parsedValue)) {
                input.setError(getString(errorMessage));
                return null;
            }
            input.setError(null);
            return parsedValue;
        } catch (NumberFormatException exception) {
            input.setError(getString(errorMessage));
            return null;
        }
    }

    private int categoryLabel(BmiCalculator.Category category) {
        switch (category) {
            case UNDERWEIGHT:
                return R.string.underweight;
            case HEALTHY_WEIGHT:
                return R.string.healthy_weight;
            case OVERWEIGHT:
                return R.string.overweight;
            case OBESITY_CLASS_I:
                return R.string.obesity_class_i;
            case OBESITY_CLASS_II:
                return R.string.obesity_class_ii;
            case OBESITY_CLASS_III:
                return R.string.obesity_class_iii;
            default:
                throw new IllegalStateException("Unsupported BMI category: " + category);
        }
    }
}
