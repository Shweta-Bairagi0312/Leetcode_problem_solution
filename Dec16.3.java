
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            long n = sc.nextLong();

            long xor = 0;

            for (long i = 0; i < n; i++) {
                xor ^= i;
            }

            if (xor == n) {
                System.out.println(0);
            }
            else if ((xor ^ n) == 0) {
                System.out.println(1);
            }
            else {
                System.out.println(1);
            }
        }

        sc.close();
    }
}
