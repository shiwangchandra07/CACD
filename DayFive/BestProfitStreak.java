public class BestProfitStreak {
    public static void main(String[] args) {
        int[] profits = {-2, 1, -3, 4, -1, 2, 1, -5};

        int currentStreak = profits[0];
        int bestStreak = profits[0];

        for (int i = 1; i < profits.length; i++) {
            int today = profits[i];

            if (currentStreak + today > today) {
                currentStreak = currentStreak + today;
            } else {
                currentStreak = today;
            }

            if (currentStreak > bestStreak) {
                bestStreak = currentStreak;
            }
        }

        System.out.println("Best Unbroken Streak Total: " + bestStreak);
    }
}