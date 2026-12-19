import java.util.Scanner;

public class NextDayCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Current Date (DD-MM-YYYY): ");
        String input = scanner.next().trim();

        String[] parts = input.split("-");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        boolean isLeapYear = false;
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            isLeapYear = true;
        }

        int maxDays = 0;
        if (month == 1 || month == 3 || month == 5 || month == 7 ||
            month == 8 || month == 10 || month == 12) {
            maxDays = 31;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30;
        } else if (month == 2) {
            if (isLeapYear) {
                maxDays = 29;
            } else {
                maxDays = 28;
            }
        } else {
            System.out.println("Invalid month entered.");
            scanner.close();
            return;
        }

        if (day < 1 || day > maxDays) {
            System.out.println("Invalid day for the given month/year.");
            scanner.close();
            return;
        }

        int nextDay = day;
        int nextMonth = month;
        int nextYear = year;

        if (day < maxDays) {
            nextDay = day + 1;
        } else {
            nextDay = 1;
            if (month == 12) {
                nextMonth = 1;
                nextYear = year + 1;
            } else {
                nextMonth = month + 1;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", nextDay, nextMonth, nextYear);

        scanner.close();
    }
}