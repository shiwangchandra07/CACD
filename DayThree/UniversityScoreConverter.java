import java.util.Scanner;

public class UniversityScoreConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read the 3 subject marks (out of 100)
        System.out.print("Enter Mark 1: ");
        int m1 = scanner.nextInt();

        System.out.print("Enter Mark 2: ");
        int m2 = scanner.nextInt();

        System.out.print("Enter Mark 3: ");
        int m3 = scanner.nextInt();

        // 2. Calculate percentage and 10-point score
        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;

        // 3. Check subject and honors floor conditions
        boolean anyBelow40 = (m1 < 40 || m2 < 40 || m3 < 40);
        boolean allAtLeast50 = (m1 >= 50 && m2 >= 50 && m3 >= 50);

        // 4. Determine academic standing
        String standing;

        if (anyBelow40 || score < 4.0) {
            standing = "Fail";
        } else if (score >= 8.5 && allAtLeast50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else {
            standing = "Pass";
        }

        // 5. Print formatted output
        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, standing);

        scanner.close();
    }
}