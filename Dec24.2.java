
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] pos = new int[n + 1];

            // Store the position of each number
            for (int i = 1; i <= n; i++) {
                int x = sc.nextInt();
                pos[x] = i;
            }

            long totalDistance = 0;
            int current = 1;

            // Visit boxes in decreasing order
            for (int i = n; i >= 1; i--) {
                totalDistance += Math.abs(current - pos[i]);

                current = pos[i];
            }

            System.out.println(totalDistance);
        }

        sc.close();
    }
}
