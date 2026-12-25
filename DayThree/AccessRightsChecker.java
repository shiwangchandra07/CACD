import java.util.Scanner;

public class AccessRightsChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define permission flag weights
        int VIEW = 1;    // 001
        int EDIT = 2;    // 010
        int DELETE = 4;  // 100

        // 1. Read the numeric permission code
        System.out.print("Permission Code: ");
        int code = scanner.nextInt();

        // 2. Test each right independently using bitwise AND (&)
        String canView = (code & VIEW) != 0 ? "Yes" : "No";
        String canEdit = (code & EDIT) != 0 ? "Yes" : "No";
        String canDelete = (code & DELETE) != 0 ? "Yes" : "No";

        // 3. Print formatted output
        System.out.printf("Code %d -> View: %s | Edit: %s | Delete: %s%n",
                code, canView, canEdit, canDelete);

        scanner.close();
    }
}