

import java.util.Scanner;

public class LoanApprovalScreener {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        // 1. Read the three applicant inputs
        System.out.print("Credit Score (0-900): ");
        int creditScore = scanner.nextInt();

        System.out.print("Annual Income (Rs): ");
        double annualIncome = scanner.nextDouble();

        System.out.print("Debt Ratio (%): ");
        double debtRatio = scanner.nextDouble();

        // 2. Apply priority screening rules
        String decision;

        if (creditScore < 600) {
            decision = "Rejected";
        } else if (creditScore >= 750 && debtRatio <= 40.0) {
            decision = "Approved (Prime 9.0%)";
        } else if (creditScore >= 600 && creditScore <= 749
                && debtRatio <= 35.0 && annualIncome >= 400_000) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }

        // 3. Print the final decision label
        System.out.println("Loan Decision: " + decision);

        scanner.close();
    }
    }
}