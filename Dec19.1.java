import java.util.*;

public class Main {

    static void eulerPhi(int n) {

        int[] phi = new int[n + 1];

        // Initialize array
        for (int i = 0; i <= n; i++) {
            phi[i] = i;
        }

        // Apply Euler's Phi formula
        for (int p = 2; p <= n; p++) {

            // Check whether p is prime
            if (phi[p] == p) {

                for (int j = p; j <= n; j += p) {

                    phi[j] = phi[j] - phi[j] / p;
                }
            }
        }

        // Print Euler Phi values
        for (int i = 1; i <= n; i++) {
            System.out.println("phi(" + i + ") = " + phi[i]);
        }
    }
