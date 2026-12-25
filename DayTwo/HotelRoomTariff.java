import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read booking inputs
        System.out.print("Room Type (S/D/U): ");
        char roomType = Character.toUpperCase(scanner.next().charAt(0));

        System.out.print("Nights: ");
        int nights = scanner.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        boolean isPeakSeason = scanner.next().equalsIgnoreCase("Yes");

        System.out.print("Weekend (Yes/No): ");
        boolean isWeekend = scanner.next().equalsIgnoreCase("Yes");

        System.out.print("Breakfast (Yes/No): ");
        boolean includeBreakfast = scanner.next().equalsIgnoreCase("Yes");

        // 2. Determine base nightly rate using a Java 17 switch expression
        double baseRate = switch (roomType) {
            case 'S' -> 2500.0;
            case 'D' -> 4000.0;
            case 'U' -> 7000.0;
            default -> {
                System.out.println("Invalid room type entered.");
                yield -1.0;
            }
        };

        if (baseRate == -1.0) {
            scanner.close();
            return;
        }

        // 3. Apply 25% peak-season uplift directly onto the base rate
        double nightlyRate = isPeakSeason ? baseRate * 1.25 : baseRate;

        // 4. Add per-night extras
        if (isWeekend) {
            nightlyRate += 500.0;
        }
        if (includeBreakfast) {
            nightlyRate += 350.0;
        }

        // 5. Multiply by total nights
        double totalBill = nightlyRate * nights;

        // 6. Print formatted output
        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);

        scanner.close();
    }
}