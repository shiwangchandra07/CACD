import java.util.Scanner;

public class ParcelPriorityAssigner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read shipment attributes
        System.out.print("Fragile (Yes/No): ");
        boolean isFragile = scanner.next().equalsIgnoreCase("Yes");

        System.out.print("Perishable (Yes/No): ");
        boolean isPerishable = scanner.next().equalsIgnoreCase("Yes");

        System.out.print("Express (Yes/No): ");
        boolean isExpress = scanner.next().equalsIgnoreCase("Yes");

        System.out.print("Distance (km): ");
        int distance = scanner.nextInt();

        // 2. Sum additive priority points using separate if statements
        int score = 0;

        if (isFragile) {
            score += 40;
        }
        if (isPerishable) {
            score += 50;
        }
        if (isExpress) {
            score += 30;
        }
        if (distance > 200) {
            score += 20;
        }

        // 3. Assign urgency tier based on the total score
        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        // 4. Print formatted output
        System.out.printf("Priority Score: %d | Tier: %s%n", score, tier);

        scanner.close();
    }
}