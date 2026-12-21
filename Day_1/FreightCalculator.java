import java.util.Scanner;

public class FreightCalculator {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter zone");
            char zone = sc.next().charAt(0);

            System.out.println("Enter weight");
            double weight = sc.nextDouble();

            System.out.println("Is cargo hazardous? yes or no");
            String hazard = sc.next();

            System.out.println("Is priority required? yes or no");
            String priority = sc.next();

            int rate = 0;

            switch (zone) {
                case 'N':
                    rate = 12;
                    break;
                case 'S':
                    rate = 15;
                    break;
                case 'E':
                    rate = 18;
                    break;
                case 'W':
                    rate = 14;
                    break;
                default:
                    System.out.println("Invalid zone");
                    return;
            }

            double baseCharge = weight * rate;
            double heavyFee = 0;
            double hazardFee = 0;

            if (weight > 50) {
                heavyFee = baseCharge * 0.10;
            }

            if (hazard.equalsIgnoreCase("yes")) {
                hazardFee = 500;
            }

            double total = baseCharge + heavyFee + hazardFee;

            if (priority.equalsIgnoreCase("yes")) {
                total = total * 1.25;
            }

            System.out.println("Base Charge = " + baseCharge);
            System.out.println("Heavy Fee = " + heavyFee);
            System.out.println("Hazard Fee = " + hazardFee);
            System.out.println("Priority Total = " + total);
        }
    }
}