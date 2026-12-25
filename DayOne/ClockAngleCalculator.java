import java.util.Scanner;

public class ClockAngleCalculator {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // 1. Read time in HH:MM format
            System.out.print("Time: ");
            String input = sc.nextLine().trim();

            // Split input into hour and minute
            String[] parts = input.split(":");
            int hour = Integer.parseInt(parts[0]);
            int minute = Integer.parseInt(parts[1]);

            // 2. Calculate hand positions in degrees
            double hourAngle = (hour % 12) * 30.0 + minute * 0.5;
            double minuteAngle = minute * 6.0;

            // 3. Find the absolute difference
            double angle = Math.abs(hourAngle - minuteAngle);

            // 4. Calculate the smaller angle
            if (angle > 180.0) {
                angle = 360.0 - angle;
            }

            // 5. Print formatted output
            System.out.printf(
                "Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
                hour, minute, angle
            );
        }
    }
}