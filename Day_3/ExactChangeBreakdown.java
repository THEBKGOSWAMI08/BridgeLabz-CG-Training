package Day_3;
import java.util.Scanner;

public class ExactChangeBreakdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int paid = sc.nextInt();
        int fare = sc.nextInt();

        int change = paid - fare;
        System.out.println("Change Owed: Rs " + change);

        if (change < 0) {
            System.out.println("Insufficient amount paid.");
            sc.close();
            return;
        }

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        String result = "";

        for (int i = 0; i < denominations.length; i++) {
            int note = denominations[i];
            int count = change / note;
            if (count > 0) {
                if (result.length() > 0) {
                    result = result + " | ";
                }
                result = result + note + "x" + count;
                change = change % note;
            }
        }

        System.out.println(result);

        sc.close();
    }
}