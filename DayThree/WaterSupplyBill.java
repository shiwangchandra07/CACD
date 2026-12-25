import java.util.Scanner;

public class WaterSupplyBill {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read water usage in kiloliters (kL)
        System.out.print("Usage (kL): ");
        double usage = scanner.nextDouble();

        if (usage < 0) {
            System.out.println("Invalid usage: value cannot be negative.");
            scanner.close();
            return;
        }

        // 2. Calculate progressive usage charge across the three slabs
        double usageCharge;
        if (usage <= 20) {
            usageCharge = usage * 15.0;
        } else if (usage <= 50) {
            usageCharge = (20 * 15.0) + (usage - 20) * 28.0;
        } else {
            usageCharge = (20 * 15.0) + (30 * 28.0) + (usage - 50) * 42.0;
        }

        // 3. Apply conservation rebate (< 15 kL) or water-stress levy (> 60 kL)
        double rebate = 0.0;
        double levy = 0.0;

        if (usage < 15) {
            rebate = 100.0;
        } else if (usage > 60) {
            levy = usageCharge * 0.12;
        }

        double total = Math.max(0.0, usageCharge - rebate + levy);

        // 4. Print formatted output
        if (rebate > 0) {
            System.out.printf("Usage Charge: Rs %.2f | Rebate: Rs %.2f | Total: Rs %.2f%n",
                    usageCharge, rebate, total);
        } else if (levy > 0) {
            System.out.printf("Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f%n",
                    usageCharge, levy, total);
        } else {
            System.out.printf("Usage Charge: Rs %.2f | Total: Rs %.2f%n",
                    usageCharge, total);
        }

        scanner.close();
    }
}