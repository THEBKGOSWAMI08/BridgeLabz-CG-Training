# Java Programming Practice

## Overview

This repository documents the Java programming exercises completed during the BridgeLabz CG training program. The work is organized into day-wise folders, with each exercise demonstrating core Java concepts, conditional logic, input handling, and calculation workflows.

## Repository Structure

```text
.
|-- Day_1/
|   |-- ClockAngleCalculator.java
|   |-- FreightCalculator.java
|   |-- IncomeTaxCalculator.java
|   `-- NextDayCalculator.java
|-- Day_2/
|   `-- LoanApprovalScreener.java
`-- README.md
```

## Daily Progress

### Day 1

Day 1 focused on building a strong foundation in Java console applications. The exercises covered user input, arithmetic calculations, validation, and conditional control flow.

#### Clock Angle Calculator

**File:** `Day_1/ClockAngleCalculator.java`

- Accepts time in `HH:MM` format.
- Validates the entered hour and minute values.
- Calculates the angles formed by the hour and minute hands.
- Returns the smaller angle between the two hands.

**Key concepts:** Scanner input, string splitting, arithmetic operations, validation, and the `Math` class.

#### Freight Calculator

**File:** `Day_1/FreightCalculator.java`

- Accepts the shipping zone, cargo weight, hazardous-cargo status, and priority status.
- Applies zone-specific freight rates.
- Calculates a heavy-cargo surcharge when applicable.
- Adds hazardous-cargo and priority-service charges.
- Displays the base charge and complete cost breakdown.

**Key concepts:** Switch statements, conditional logic, methods of the `String` class, and numerical calculations.

#### Income Tax Calculator

**File:** `Day_1/IncomeTaxCalculator.java`

- Accepts annual income from the user.
- Applies progressive income-tax slabs.
- Calculates a 4 percent cess on the base tax.
- Determines the total tax liability and net salary.

**Key concepts:** Progressive calculations, multi-level `if-else` statements, and double-precision arithmetic.

#### Next Day Calculator

**File:** `Day_1/NextDayCalculator.java`

- Accepts a date in `DD-MM-YYYY` format.
- Validates the month and the number of days in the given month.
- Identifies leap years.
- Calculates and displays the date for the following day, including year transitions.

**Key concepts:** Date validation, leap-year logic, modular conditions, and calendar calculations.

### Day 2

Day 2 focused on applying conditional and business-rule logic to a practical financial screening scenario.

#### Loan Approval Screener

**File:** `Day_2/LoanApprovalScreener.java`

- Accepts credit score, annual income, and debt ratio.
- Rejects applications with a credit score below 600.
- Assigns approved prime or standard loan categories based on eligibility rules.
- Sends applications outside the automatic approval criteria to manual review.

**Key concepts:** Nested conditions, compound eligibility criteria, console input, and decision-based output.

## Technologies Used

- Java
- Java Standard Library
- `java.util.Scanner`
- Object-oriented and procedural programming concepts

## Running the Programs

Navigate to the repository directory and compile a Java source file:

```bash
javac Day_1/ClockAngleCalculator.java
```

Run the compiled program:

```bash
java -cp Day_1 ClockAngleCalculator
```

Repeat the same process for any program by replacing the file path and class name. For example:

```bash
javac Day_2/LoanApprovalScreener.java
java -cp Day_2 LoanApprovalScreener
```
