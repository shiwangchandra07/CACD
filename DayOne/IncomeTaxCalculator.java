

import java.util.Scanner;

public class IncomeTaxCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read the annual taxable income from the user
        System.out.print("Annual Taxable Income: Rs ");
        double income = scanner.nextDouble();

        double baseTax = 0.0;

        // 2. Calculate tax using progressive slabs
        if (income <= 300_000) {
            baseTax = 0.0;
        } else if (income <= 700_000) {
            // Only the amount above 3,00,000 is taxed at 5%
            baseTax = (income - 300_000) * 0.05;
        } else if (income <= 1_200_000) {
            // Max tax from 3L-7L slab (400,000 * 5% = 20,000) + 10% on amount above 7L
            double slab2Tax = 400_000 * 0.05;
            baseTax = slab2Tax + (income - 700_000) * 0.10;
        } else {
            // Max tax from 3L-7L (20,000) + max tax from 7L-12L (50,000) + 15% above 12L
            double slab2Tax = 400_000 * 0.05;
            double slab3Tax = 500_000 * 0.10;
            baseTax = slab2Tax + slab3Tax + (income - 1_200_000) * 0.15;
        }

        // 3. Calculate 4% cess, total tax, and net take-home pay
        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netTakeHome = income - totalTax;

        // 4. Print the formatted report (matching the sample output)
        System.out.printf("Base Tax       : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)      : Rs %.2f%n", cess);
        System.out.printf("Total Tax      : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home  : Rs %.2f%n", netTakeHome);

        scanner.close();
    }
}
