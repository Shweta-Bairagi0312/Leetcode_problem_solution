
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            long sum = 0;
            int parity = 0;

            HashMap<Long, Long> freq = new HashMap<>();

            freq.put(0L, 1L);

            long ans = 0;

            for (int i = 0; i < n; i++) {

                String command = sc.next();

                if (command.equals("S")) {
                    parity ^= 1;
                } else {
                    long x = sc.nextLong();

                    if (parity == 0) {
                        sum += x;
                    } else {
                        sum -= x;
                    }
                }

                if (parity == 0) {
                    ans += freq.getOrDefault(sum, 0L);
                    freq.put(sum, freq.getOrDefault(sum, 0L) + 1);
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
