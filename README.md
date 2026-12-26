# Task 2: Milk Slip Pricing Engine

## Overview
This Java program reads `data/golden_cases.csv`, processes the 20 rows marked `ACCEPTED`, calculates each amount with `BigDecimal`, compares it with `expected_amount`, and prints `OK` or `WRONG`. It also prints every non-accepted row with its status and `why` explanation, followed by the total and a short program explanation.

## Requirements
- Java 17 or newer
- No external libraries are required.

## Run
From the repository's root folder:

```bash
javac -d out src/MilkSlipPricingEngine.java
java -cp out MilkSlipPricingEngine data/golden_cases.csv
```

The program defaults to `data/golden_cases.csv` if no file path is supplied:

```bash
java -cp out MilkSlipPricingEngine
```

## Calculation
Litres are parsed directly from their CSV text and rounded to one decimal place using `RoundingMode.HALF_UP`. The rounded litres are multiplied by `expected_rate`; the result is then rounded to two decimal places using `HALF_UP`. `BigDecimal` is used for exact decimal arithmetic rather than binary floating-point `double`.

## Project files
- `src/MilkSlipPricingEngine.java` — Java implementation.
- `data/golden_cases.csv` — supplied task dataset (36 cases).
- `results/printed-result.txt` — complete console output from the program.

## Expected check
There are 20 accepted cases. All 20 calculated amounts should match the supplied expected amounts, and the total should be **Rs. 4448.85**.
