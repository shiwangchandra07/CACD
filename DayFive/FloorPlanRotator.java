import java.util.Arrays;

public class FloorPlanRotator {
    public static void main(String[] args) {
        
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = grid.length; // 3

        
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;

            while (left < right) {
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;

                left++;
                right--;
            }
        }

       
        System.out.print("Rotated 90 Clockwise:");
        for (int i = 0; i < n; i++) {
            System.out.print(Arrays.toString(grid[i]));
        }
        System.out.println();
    }
}