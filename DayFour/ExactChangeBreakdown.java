import java.util.Scanner;

public class ExactChangeBreakdown {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read paid amount and ticket fare
        System.out.print("Paid (Rs): ");
        int paid = scanner.nextInt();

        System.out.print("Ticket Fare (Rs): ");
        int fare = scanner.nextInt();

        // Check if enough money was paid
        if (paid < fare) {
            System.out.println("Insufficient amount paid.");
            scanner.close();
            return;
        }

        // 2. Calculate total change owed
        int change = paid - fare;
        System.out.println("Change Owed: Rs " + change);

        if (change == 0) {
            System.out.println("No change needed.");
            scanner.close();
            return;
        }

        // 3. Available Indian denominations from largest to smallest
        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        StringBuilder result = new StringBuilder();

        // 4. Greedy loop: divide to get count, modulo (%) to get remaining amount
        for (int note : denominations) {
            int count = change / note;
            if (count > 0) {
                if (result.length() > 0) {
                    result.append(" | ");
                }
                result.append(note).append("x").append(count);
                change = change % note;
            }
        }

        // 5. Print the formatted breakdown
        System.out.println(result);

        scanner.close();
    }
}