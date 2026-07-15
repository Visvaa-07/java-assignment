import java.util.*;

public class Table {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int n;
        while (true) {
            System.out.print("Enter array size (for P×P array): ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                if (n > 0)
                    break;
            } else {
                sc.next();
            }
            System.out.println("Invalid input! Size must be a positive integer.");
        }
        int[][] arr = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = (random.nextInt(8) + 1) * 2;
            }
        }
        System.out.println("\nGenerated 2D Array:");
        printTable(arr, -1);
        int target;
        while (true) {
            System.out.print("\nEnter an even number between 2 and 16 to highlight: ");
            if (sc.hasNextInt()) {
                target = sc.nextInt();
                if (target >= 2 && target <= 16 && target % 2 == 0)
                    break;
            } else {
                sc.next();
            }
            System.out.println("Invalid input!");
        }
        int count = 0;
        for (int[] row : arr) {
            for (int value : row) {
                if (value == target)
                    count++;
            }
        }
        System.out.println("\nHighlighted Array:");
        printTable(arr, target);
        System.out.println("\nNumber " + target + " appeared " + count + " time(s).");
        sc.close();
    }
    public static void printTable(int[][] arr, int target) {
        int n = arr.length;
        System.out.print("     ");
        for (int j = 0; j < n; j++) {
            System.out.printf("%5s", String.format("%02d", j));
        }
        System.out.println();
        System.out.print("    ");
        for (int j = 0; j < n; j++) {
            System.out.print("+----");
        }
        System.out.println("+");
        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
            for (int j = 0; j < n; j++) {
                if (arr[i][j] == target) {
                    System.out.printf("|[%2d]", arr[i][j]);
                } else {
                    System.out.printf("| %2d ", arr[i][j]);
                }
            }
            System.out.println("|");
            System.out.print("    ");
            for (int j = 0; j < n; j++) {
                System.out.print("+----");
            }
            System.out.println("+");
        }
    }
}