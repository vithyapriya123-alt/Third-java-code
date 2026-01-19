import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of months: ");
        int n = sc.nextInt();

        int branch1[] = new int[n];
        int branch2[] = new int[n];
        int totalSales[] = new int[n];

        System.out.println("Enter sales of Branch 1:");
        for (int i = 0; i < n; i++) {
            branch1[i] = sc.nextInt();
        }

        System.out.println("Enter sales of Branch 2:");
        for (int i = 0; i < n; i++) {
            branch2[i] = sc.nextInt();
        }

        // Adding both branch sales
        for (int i = 0; i < n; i++) {
            totalSales[i] = branch1[i] + branch2[i];
        }

        System.out.println("Total Monthly Sales:");
        for (int i = 0; i < n; i++) {
            System.out.println("Month " + (i + 1) + ": " + totalSales[i]);
        }

        sc.close();
    }
}