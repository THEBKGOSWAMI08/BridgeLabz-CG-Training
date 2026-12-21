# Java Problem Solving Journal

This repository documents my daily Java programming practice, problem-solving approaches, and learning progress. The solutions are organized into day-wise folders and cover console input, conditional logic, calculations, validation, and basic bitwise operations.

## Progress Overview

<div align="center">

| Total Days Completed | Total Problems Solved | Last Updated |
|:---:|:---:|:---:|
| 3 | 10 | 2026-12-21 |

</div>

## Daily Progress

| Day | Date | Topics Explored | Problems Solved | Solutions |
|---|---|---|---:|---|
| [Day 1](Day_1/) | 2026-12-18 | Console input, switch statements, progressive calculations, angle calculations, calendar validation | 4 | [View solutions](Day_1/) |
| [Day 2](Day_2/) | 2026-12-19 | Eligibility decisions, overlap geometry, quadratic equations, cumulative tariffs | 4 | [View solutions](Day_2/) |
| [Day 3](Day_3/) | 2026-12-21 | Threshold-based mode selection, bitwise permission flags | 2 | [View solutions](Day_3/) |

## Day-Wise Learning Journal

<details>
<summary><strong>Day 01 — Console Applications and Calculation Logic (4 Problems)</strong></summary>

### Problems Solved

| # | Problem Name | Concepts Applied | Approach | Solution |
|---|---|---|---|---|
| 1 | Freight Charge Calculator | `switch`, multi-step calculations, `String` comparison | Select the zone rate, calculate the base charge, add heavy and hazardous surcharges, then apply priority pricing. | [FreightCalculator.java](Day_1/FreightCalculator.java) |
| 2 | Progressive Income Tax Calculator | `if-else` chains, slab calculations, cess | Check the income against each slab and calculate tax only on the taxable portion above each threshold. | [TaxCalculator.java](Day_1/TaxCalculator.java) |
| 3 | Smaller Clock Angle Calculator | String parsing, modular arithmetic, `Math.abs`, `Math` formatting | Convert the hour and minute hand angles from the input time, find their difference, and return the smaller angle. | [ClockAngleCalculator.java](Day_1/ClockAngleCalculator.java) |
| 4 | Next Valid Date Calculator | String parsing, leap-year logic, month lengths, date rollover | Validate the date and leap year, determine the month's maximum days, then advance the day and handle month/year rollover. | [NextDayCalculator.java](Day_1/NextDayCalculator.java) |

### What I Learned

- A freight charge can be separated into independent base, conditional, and final-adjustment stages, making the calculation easier to verify.
- Progressive tax calculations must be based on amounts between successive thresholds rather than applying one percentage to the full income.
- Clock hand calculations combine a fixed 30-degree-per-hour rule with the minute hand's effect on the hour hand.
- Calendar calculations require checking leap years before determining February's length and validating dates before calculating a rollover.

### Interesting Approaches

**Clock angle calculation**

The hour hand does not remain fixed at a whole-hour position; its angle also advances while the minute hand moves.

```java
double hourAngle = (hour % 12) * 30 + minute * 0.5;
double minuteAngle = minute * 6;
double angle = Math.abs(hourAngle - minuteAngle);

if (angle > 180) {
    angle = 360 - angle;
}
```

This produces the smaller angle on a 360-degree clock face. If the absolute difference is more than 180 degrees, subtracting it from 360 gives the alternate angle.

**Next date calculation**

The leap-year condition is written in one boolean expression:

```java
boolean isLeapYear =
        (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
```

This distinguishes century years correctly: divisible by 400 is a leap year, but divisible only by 100 is not.

### Problem of the Day

**[Next Day Calculator](Day_1/NextDayCalculator.java)** is the strongest problem of this day because it combines input validation, leap-year rules, month-specific limits, and end-of-month/year transitions in one flow.

### Mistakes, Observations and Takeaways

| Observation | Takeaway |
|---|---|
| The freight surcharge uses `weight > 50`, while the exact weight of 50 is not a surcharge case. | The actual threshold should be confirmed when requirements specify a boundary. |
| The clock and next-date programs convert numeric input after splitting strings without separately checking that every part is numeric. | Parsing should include format validation to prevent `NumberFormatException`. |
| `TaxCalculator` does not reject negative income. | Real-world validation should include a non-negative income check. |

</details>

<details>
<summary><strong>Day 02 — Eligibility, Geometry and Root Calculations (4 Problems)</strong></summary>

### Problems Solved

| # | Problem Name | Concepts Applied | Approach | Solution |
|---|---|---|---|---|
| 1 | Hotel Room Tariff Calculator | Character and `String` input, surcharges, cumulative totals | Validate the room type, build the nightly rate with peak, weekend, and breakfast additions, then multiply by nights. | [HotelRoomTariff.java](Day_2/HotelRoomTariff.java) |
| 2 | Quadratic Equation Root Solver | Discriminant, `Math.sqrt`, floating-point conditions | Calculate the discriminant, then use its sign to select real, repeated, or complex-root output. | [QuadraticRoots.java](Day_2/QuadraticRoots.java) |
| 3 | Loan Approval Screener | Ordered eligibility conditions, compound conditions, decision categories | Check rejection first, then prime and standard approval criteria, and assign manual review otherwise. | [LoanApprovalScreener.java](Day_2/LoanApprovalScreener.java) |
| 4 | Rectangle Overlap and Area Checker | Coordinate geometry, `Math.min`, `Math.max`, overlap dimensions | Find the intersection width and height from the innermost right/bottom and outermost left/top coordinates. | [RectangleOverlapChecker.java](Day_2/RectangleOverlapChecker.java) |

### What I Learned

- Ordered `if-else` conditions matter in eligibility problems because a rejected application must not pass into later approval categories.
- The discriminant provides a compact way to classify quadratic roots before calculating either root.
- Rectangle overlap can be calculated without testing every combination of rectangle edges.
- Multiple optional hotel charges are independent additions, so each surcharge can be checked and applied separately.

### Interesting Approaches

**Rectangle intersection geometry**

The overlap width is the difference between the smaller right edge and the larger left edge. The same pattern is repeated for the height.

```java
int width = Math.min(x2, x4) - Math.max(x1, x3);
int height = Math.min(y2, y4) - Math.max(y1, y3);
```

If both values are greater than zero, a two-dimensional overlap exists and their product is the overlap area.

**Loan decision precedence**

The implementation evaluates the rejected category before the approval categories. This prevents a low credit score from reaching the broader manual-review or approval branches.

### Problem of the Day

**[Loan Approval Screener](Day_2/LoanApprovalScreener.java)** is the most educational decision problem from this day because it shows how business rules become ordered conditions and how edge conditions affect the final category.

### Mistakes, Observations and Takeaways

| Observation | Takeaway |
|---|---|
| Quadratic roots are computed using `a` directly, but the implementation has no guard for `a == 0`. | A quadratic solver should distinguish linear equations from quadratic equations. |
| The hotel tariff can accept zero or negative night counts because it does not validate `nights`. | Night count should be checked against the intended booking range before calculation. |
| The loan checks credit score below 600 first, so all later branches receive a score of at least 600. | The rejection-first structure is a clear way to enforce hard eligibility rules. |

### Alternative Approaches

| Implemented Approach | Alternative Approach | Trade-off |
|---|---|---|
| Rectangle dimensions are calculated from coordinate differences. | Express overlap using the four-coordinate collision condition. | The coordinate-difference approach is easier to read and also calculates the overlap area directly. |

</details>

<details>
<summary><strong>Day 03 — Seasonal Modes and Bitwise Permission Flags (2 Problems)</strong></summary>

### Problems Solved

| # | Problem Name | Concepts Applied | Approach | Solution |
|---|---|---|---|---|
| 9 | Smart Thermostat Seasonal Energy Mode Selector | Nested conditions, temperature thresholds, character input | Select the summer or winter branch, then classify the temperature into the corresponding operating mode. | [AcTemp.java](Day_3/AcTemp.java) |
| 10 | Combined Access Rights Checker | Bitwise AND, numeric permission masks | Test each access flag independently against the combined permission code and print a yes/no result. | [CombinedAccessRightsChecker.java](Day_3/CombinedAccessRightsChecker.java) |

### What I Learned

- Season selection can be kept separate from temperature classification, making the two decision layers easier to follow.
- A numeric mask can represent several independent permissions as powers of two.
- Testing a permission with `code & flag` reveals whether the corresponding bit is present.

### Interesting Approaches

**Independent permission checks**

Each right is tested with the same bitwise pattern:

```java
if ((code & 1) == 1) {
    // View permission is present
}
```

The `&` operation keeps only bits shared by the code and the flag. Because each flag has a unique power-of-two value, the result is non-zero only for the matching permission. This solution uses:

- `1` for View
- `2` for Edit
- `4` for Delete

### Problem of the Day

**[Combined Access Rights Checker](Day_3/CombinedAccessRightsChecker.java)** is worth highlighting because it demonstrates compact representation and independent decoding of multiple permissions. The bitwise approach avoids separate variables or permissions for each right.

### Mistakes, Observations and Takeaways

| Observation | Takeaway |
|---|---|
| `AcTemp` expects `S` or `W` exactly; lowercase input falls into the invalid-season branch. | Normalizing input with `Character.toUpperCase` or `String.toUpperCase` would make season input more consistent. |
| The access checker does not reject negative or values outside the expected three-bit range. | Permission-mask input can be validated to keep values within `0-7`. |

</details>

## Concept Evolution

| Concept | First Encountered | Practical Application |
|---|---|---|
| Console input with `Scanner` | Day 01 | Freight, tax, time, and calendar calculations |
| `switch` statements | Day 01 | Freight zone selection |
| Ordered `if-else` conditions | Day 01 | Tax slabs and calendar month groups |
| Progressive calculations | Day 01 | Income tax applied in portions across slab thresholds |
| Date validation | Day 01 | Leap-year and next-date handling |
| Nested conditions | Day 01 | Freight and thermostat mode classification |
| Compound eligibility rules | Day 02 | Loan approval and rejection decisions |
| Geometric overlap calculations | Day 02 | Intersection dimensions and overlap area |
| Discriminant-based classification | Day 02 | Real, repeated, or complex quadratic roots |
| Independent threshold accumulation | Day 02 | Room tariff additions and final nightly cost |
| Bitwise flags | Day 03 | View, edit, and delete permission decoding |

## Concepts Worth Revisiting

| Concept | Encountered On | Reason to Revisit |
|---|---|---|
| Input validation | Day 01 | Parsing, range checks, and format validation prevent runtime exceptions and invalid calculations. |
| Boundary conditions | Day 01, Day 02 | Calendar limits, exact surcharge thresholds, and ordered eligibility ranges require precise comparisons. |
| Quadratic equations with special coefficients | Day 02 | The current root formula should also handle `a == 0` as a linear equation. |
| Bitwise permission masks | Day 03 | Mask ranges, combined flags, and validation are useful for access-control problems. |
