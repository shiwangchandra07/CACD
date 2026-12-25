import java.util.Scanner;

public class RectangleOverlapChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read coordinates for Zone 1 (bottom-left and top-right)
        System.out.print("Zone 1 bottom-left (x1 y1): ");
        int x1 = scanner.nextInt();
        int y1 = scanner.nextInt();

        System.out.print("Zone 1 top-right (x2 y2): ");
        int x2 = scanner.nextInt();
        int y2 = scanner.nextInt();

        // 2. Read coordinates for Zone 2 (bottom-left and top-right)
        System.out.print("Zone 2 bottom-left (x3 y3): ");
        int x3 = scanner.nextInt();
        int y3 = scanner.nextInt();

        System.out.print("Zone 2 top-right (x4 y4): ");
        int x4 = scanner.nextInt();
        int y4 = scanner.nextInt();

        // 3. Calculate overlap width and height
        int overlapWidth = Math.min(x2, x4) - Math.max(x1, x3);
        int overlapHeight = Math.min(y2, y4) - Math.max(y1, y3);

        // 4. Check if both dimensions are strictly positive
        if (overlapWidth > 0 && overlapHeight > 0) {
            int overlapArea = overlapWidth * overlapHeight;
            System.out.println("Zones Overlap: Yes | Overlap Area: " + overlapArea + " sq.m");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }

        scanner.close();
    }
}