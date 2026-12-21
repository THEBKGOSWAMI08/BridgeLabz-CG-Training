import java.util.Scanner;

public class QuadraticRoots{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Discriminant: " + d + " | Nature: Two Real Roots");
            System.out.println("Root 1: " + r1 + " | Root 2: " + r2);
        } else if (d == 0) {
            double r = -b / (2 * a);
            System.out.println("Discriminant: " + d + " | Nature: One Repeated Real Root");
            System.out.println("Root: " + r);
        } else {
            System.out.println("Discriminant: " + d + " | Nature: Complex (No Real Roots)");
        }

        sc.close();
    }
}