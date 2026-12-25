import java.util.Scanner;

public class SmartThermostat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read season and room temperature
        System.out.print("Season (S for Summer / W for Winter): ");
        char season = Character.toUpperCase(scanner.next().charAt(0));

        System.out.print("Room Temp (C): ");
        int temp = scanner.nextInt();

        String seasonName;
        String mode;

        // 2. Branch on season and apply matching temperature bands
        switch (season) {
            case 'S' -> {
                seasonName = "Summer";
                if (temp > 28) {
                    mode = "High Cool";
                } else if (temp >= 23) {
                    mode = "Eco Cool";
                } else {
                    mode = "Fan Only";
                }
            }
            case 'W' -> {
                seasonName = "Winter";
                if (temp < 16) {
                    mode = "High Heat";
                } else if (temp <= 22) {
                    mode = "Eco Heat";
                } else {
                    mode = "Fan Only";
                }
            }
            default -> {
                System.out.println("Invalid season entered. Please use 'S' or 'W'.");
                scanner.close();
                return;
            }
        }

        // 3. Print formatted output
        System.out.printf("Season: %s | Temp: %d C -> Mode: %s%n", seasonName, temp, mode);

        scanner.close();
    }
}