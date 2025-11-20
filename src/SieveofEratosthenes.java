import java.util.Scanner;

public class SieveofEratosthenes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        boolean[] prime = new boolean[n+1];
        for (int i = 0; i<=n; i++) {
            prime[i] = true;
        }

        for (int i = 2; (i * i) <= n; i++) {
            if (prime[i] == true) {
                for (int j = i+1; j <=n; j++) {
                    if (j % i == 0) {
                        prime[j] = false;
                    }
                }
            }
        }

        for (int i = 2; i <= n; i++) {
            if (prime[i] == true) {
                System.out.print(i+" ");
            }
        }
    }
}
