import java.util.Scanner;

public class TaxCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your income");
        double income = sc.nextDouble();

        double tax = 0;

        if (income <= 300000) {
            tax = 0;
        } else if (income <= 700000) {
            tax = (income - 300000) * 0.05;
        } else if (income <= 1200000) {
            tax = 20000 + (income - 700000) * 0.10;
        } else {
            tax = 70000 + (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netSalary = income - totalTax;

        System.out.println("Base Tax = " + tax);
        System.out.println("Cess = " + cess);
        System.out.println("Total Tax = " + totalTax);
        System.out.println("Net Salary = " + netSalary);

        sc.close();
    }
}