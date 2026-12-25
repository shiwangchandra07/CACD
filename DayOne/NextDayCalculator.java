import java.util.Scanner;

public class NextDayCalculator {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            // 1. Read date in DD-MM-YYYY format
            System.out.print("Current Date (DD-MM-YYYY): ");
            String input = scanner.next().trim();

            // Split into day, month and year
            String[] parts = input.split("-");
            int day = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int year = Integer.parseInt(parts[2]);

            // 2. Check if the year is a leap year
            boolean isLeapYear = (year % 400 == 0) ||
                    (year % 4 == 0 && year % 100 != 0);

            // 3. Find maximum days in the current month
            int maxDays = switch (month) {
                case 1, 3, 5, 7, 8, 10, 12 -> 31;
                case 4, 6, 9, 11 -> 30;
                case 2 -> isLeapYear ? 29 : 28;
                default -> {
                    System.out.println("Invalid month entered.");
                    yield -1;
                }
            };

            // Stop if month or day is invalid
            if (maxDays == -1 || day < 1 || day > maxDays) {
                System.out.println("Invalid date entered.");
                return;
            }

            // 4. Calculate the next day
            if (day < maxDays) {
                day++;
            } else {
                day = 1;
                month++;

                if (month > 12) {
                    month = 1;
                    year++;
                }
            }

            // 5. Print formatted output
            System.out.printf("Next Date: %02d-%02d-%04d%n",
                    day, month, year);
        }
    }
}