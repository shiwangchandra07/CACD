import java.util.Scanner;

public class TrainArrivalCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read departure time in HH:MM format
        System.out.print("Departure (HH:MM): ");
        String timeInput = scanner.next().trim();

        String[] parts = timeInput.split(":");
        int depHour = Integer.parseInt(parts[0]);
        int depMinute = Integer.parseInt(parts[1]);

        // 2. Read travel duration in minutes
        System.out.print("Travel Duration (minutes): ");
        int duration = scanner.nextInt();

        // 3. Convert everything to total minutes
        int totalMinutes = (depHour * 60 + depMinute) + duration;

        // 4. Calculate day rollover and remaining clock time (1440 mins = 1 day)
        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrHour = remainingMinutes / 60;
        int arrMinute = remainingMinutes % 60;

        // 5. Print formatted output with leading zeros (%02d)
        if (daysAhead == 0) {
            System.out.printf("Arrival Time: %02d:%02d%n", arrHour, arrMinute);
        } else if (daysAhead == 1) {
            System.out.printf("Arrival Time: %02d:%02d (+1 day)%n", arrHour, arrMinute);
        } else {
            System.out.printf("Arrival Time: %02d:%02d (+%d days)%n", arrHour, arrMinute, daysAhead);
        }

        scanner.close();
    }
}