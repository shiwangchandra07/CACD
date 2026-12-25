public class SaddlePointSpotter {
    public static void main(String[] args) {
       
        int[][] grid = {
            {3, 7, 8},    
            {9, 11, 13},  
            {15, 16, 17}  
        };

        
        int rows = grid.length;       
        int cols = grid[0].length;    

        
        boolean found = false;

        
        for (int i = 0; i < rows; i++) {

            int rowMin = grid[i][0];

           
            int colIndex = 0;

            
            for (int j = 1; j < cols; j++) {
                
                if (grid[i][j] < rowMin) {
                    rowMin = grid[i][j]; 
                    colIndex = j;        
                }
            }
            
            boolean isColMax = true;

           
            for (int k = 0; k < rows; k++) {
               
                if (grid[k][colIndex] > rowMin) {
                    isColMax = false; 
                    break;            
                }
            }

            

           
            if (isColMax) {
                
                System.out.println("Saddle Point: " + rowMin
                        + " at (Row " + (i + 1) + ", Col " + (colIndex + 1) + ")");

                found = true; 
            }
        }

        
        if (!found) {
            System.out.println("No Saddle Point found.");
        }
    }
}