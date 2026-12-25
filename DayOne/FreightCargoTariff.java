import java.util.Scanner;

public class FreightCargoTariff {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read inputs
        System.out.print("Zone (N/S/E/W): ");
        char zone = Character.toUpperCase(scanner.next().charAt(0));

        System.out.print("Weight (kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Hazardous (Yes/No): ");
        boolean isHazardous = scanner.next().equalsIgnoreCase("Yes");

        System.out.print("Priority (Yes/No): ");
        boolean isPriority = scanner.next().equalsIgnoreCase("Yes");

        // 2. Determine zone rate using a switch expression (Java 14+/17)
        double ratePerKg = switch (zone) {
            case 'N' -> 12.0;
            case 'S' -> 15.0;
            case 'E' -> 18.0;
            case 'W' -> 14.0;
            default -> {
                System.out.println("Invalid zone entered.");
                yield -1.0;
            }
        };

        if (ratePerKg == -1.0) {
            scanner.close();
            return;
        }

        // 3. Calculate base charge and surcharges
        double zoneBase = weight * ratePerKg;
        double heavyFee = (weight > 50) ? zoneBase * 0.10 : 0.0;
        double hazardFee = isHazardous ? 500.0 : 0.0;

        double total = zoneBase + heavyFee + hazardFee;

        // 4. Apply priority overnight multiplier if selected
        if (isPriority) {
            total *= 1.25;
        }

        // 5. Print formatted output
        System.out.printf("Zone Base Charge  : Rs %.2f%n", zoneBase);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);

        scanner.close();
    }
}
