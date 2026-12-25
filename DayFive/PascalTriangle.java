public class PascalTriangle {
    public static void main(String[] args) {
       
        int n = 5;

    
        int[][] triangle = new int[n][n];

        for (int r = 0; r < n; r++) {

            
            for (int c = 0; c <= r; c++) {

            
                if (c == 0 || c == r) {
                    triangle[r][c] = 1;
                }
                
                else {
                    triangle[r][c] = triangle[r - 1][c - 1] + triangle[r - 1][c];
                }

            
                System.out.print(triangle[r][c] + " ");
            }

           
            System.out.println();
        }
    }
}