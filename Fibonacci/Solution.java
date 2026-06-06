import java.util.Scanner;

public class Solution {

    /**
     * ham tinh fibo thu n.
     */
    public static long fibonacci(long n) {
        if (n < 0) {
            return -1;
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        long a = 0;
        long b = 1;
        long x = 1;
        for (int i = 2; i <= n; i++) {
            if (Long.MAX_VALUE - b < a) {
                return Long.MAX_VALUE; // tràn số
            }
            x = a + b;
            a = b;
            b = x;
        }
        return x;
    }

    /**
     * ham main.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        System.out.println(fibonacci(n));
    }
}     