import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = sc.next().toUpperCase().charAt(0);
        int nights = sc.nextInt();
        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double baseRate = 0;
        if (room == 'S') {
            baseRate = 2500;
        } else if (room == 'D') {
            baseRate = 4000;
        } else if (room == 'U') {
            baseRate = 7000;
        } else {
            System.out.println("Invalid room type.");
            sc.close();
            return;
        }

        double nightlyRate = baseRate;
        if (peak.equalsIgnoreCase("Yes")) {
            nightlyRate = nightlyRate + (baseRate * 0.25);
        }
        if (weekend.equalsIgnoreCase("Yes")) {
            nightlyRate = nightlyRate + 500;
        }
        if (breakfast.equalsIgnoreCase("Yes")) {
            nightlyRate = nightlyRate + 350;
        }

        double total = nightlyRate * nights;

        System.out.println("Nightly Rate : Rs " + nightlyRate);
        System.out.println(nights + "-Night Total: Rs " + total);

        sc.close();
    }
}