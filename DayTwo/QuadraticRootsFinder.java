import java.util.Scanner;

public class QuadraticRootsFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read coefficients a, b, and c
        System.out.print("Enter a: ");
        double a = scanner.nextDouble();

        // Check that 'a' is not 0 (otherwise it's not a quadratic equation)
        if (a == 0) {
            System.out.println("Invalid input: 'a' cannot be 0.");
            scanner.close();
            return;
        }

        System.out.print("Enter b: ");
        double b = scanner.nextDouble();

        System.out.print("Enter c: ");
        double c = scanner.nextDouble();

        // 2. Calculate the discriminant: D = b*b - 4*a*c
        double discriminant = (b * b) - (4 * a * c);

        // 3. Determine root nature and calculate real roots when available
        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);

            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", discriminant);
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
        } else if (discriminant == 0) {
            double root = -b / (2 * a);

            System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", discriminant);
            System.out.printf("Root: %.2f%n", root);
        } else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", discriminant);
        }

        scanner.close();
    }
}