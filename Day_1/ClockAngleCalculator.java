import java.util.Scanner;

public class ClockAngleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Time (HH:MM): ");
        String input = scanner.next().trim();

        String[] parts = input.split(":");
        if (parts.length != 2) {
            System.out.println("Please enter time in HH:MM format.");
            scanner.close();
            return;
        }

        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid time.");
            scanner.close();
            return;
        }

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;
        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
                hour % 12 == 0 ? 12 : hour % 12, minute, angle);

        scanner.close();
    }
}
