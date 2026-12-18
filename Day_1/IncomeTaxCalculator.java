import java.util.Locale;
import java.util.Scanner;

public class IncomeTaxCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Annual Taxable Income: Rs ");
        double income = scanner.nextDouble();

        if (!Double.isFinite(income) || income < 0) {
            System.out.println("Please enter a valid non-negative income.");
            return;
        }

        // The first Rs 3,00,000 is tax-free.
        double baseTax = 0;
        if (income > 300000) {
            baseTax += (Math.min(income, 700000) - 300000) * 0.05;
        }
        if (income > 700000) {
            baseTax += (Math.min(income, 1200000) - 700000) * 0.10;
        }
        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netIncome = income - totalTax;

        System.out.printf(Locale.US, "Base Tax      : Rs %.2f%n", baseTax);
        System.out.printf(Locale.US, "Cess (4%%)     : Rs %.2f%n", cess);
        System.out.printf(Locale.US, "Total Tax     : Rs %.2f%n", totalTax);
        System.out.printf(Locale.US, "Net Take-Home : Rs %.2f%n", netIncome);
    }
}
