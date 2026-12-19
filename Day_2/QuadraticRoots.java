import java.util.Scanner;

public class QuadraticRoots {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Invalid quadratic equation");
            return;
        }

        double D = b * b - 4 * a * c;

        System.out.printf("Discriminant: %.2f | ", D);

        if (D > 0) {
            double root1 = (-b + Math.sqrt(D)) / (2 * a);
            double root2 = (-b - Math.sqrt(D)) / (2 * a);

            System.out.println("Nature: Two Real Roots");
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n",
                              root1, root2);

        } else if (D == 0) {
            double root = -b / (2 * a);

            System.out.println("Nature: Repeated Real Root");
            System.out.printf("Root: %.2f%n", root);

        } else {
            System.out.println("Nature: Complex (No Real Roots)");
        }

        sc.close();
    }
}