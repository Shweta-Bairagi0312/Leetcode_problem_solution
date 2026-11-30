import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int m = sc.nextInt();
            long k = sc.nextLong();

            long[] a = new long[m];
            for (int i = 0; i < m; i++) {
                a[i] = sc.nextLong();
            }

            Arrays.sort(a);

            // We need the exact tournament optimization
            // before applying the greedy calculation.
        }
        sc.close();
    }
}
