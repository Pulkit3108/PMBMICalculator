# BMI Calculator

A small Android application that calculates adult body mass index (BMI) from weight in kilograms and height in centimeters.

## Features

- Validates height and weight before calculating
- Displays BMI rounded to one decimal place
- Classifies the result using adult BMI categories
- Keeps the calculation logic separate from the Android UI for straightforward testing

## BMI categories

| BMI | Category |
| --- | --- |
| Below 18.5 | Underweight |
| 18.5 to below 25 | Healthy weight |
| 25 to below 30 | Overweight |
| 30 to below 35 | Class 1 obesity |
| 35 to below 40 | Class 2 obesity |
| 40 or above | Class 3 obesity |

These ranges follow the [CDC adult BMI categories](https://www.cdc.gov/bmi/adult-calculator/bmi-categories.html). BMI is a screening measure for adults age 20 and older; it is not a diagnosis or a substitute for medical advice.

## Tech stack

- Java
- Android SDK 28
- Gradle 4.6 with Android Gradle Plugin 3.2.1
- Android Support Library 28.0.0

## Project structure

```text
app/src/main/
├── java/com/example/pmbmicalculator/
│   ├── BmiCalculator.java
│   └── MainActivity.java
└── res/
    ├── layout/activity_main.xml
    └── values/strings.xml
```

## Build and run

This is a legacy Android project preserved on its original SDK and support-library generation. Use a compatible JDK and Android Studio version with Android SDK 28 installed.

1. Clone the repository.
2. Open the project in Android Studio.
3. Allow Gradle to synchronize dependencies.
4. Run the `app` configuration on an emulator or Android device.

Run the unit tests from the project root with:

```bash
./gradlew test
```

Newer Android Studio versions may recommend upgrading Gradle, the Android Gradle Plugin, or the support libraries. Those upgrades are intentionally outside this maintenance pass so the original application remains easy to understand.
