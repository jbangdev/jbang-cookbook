//JAVA 17+

import java.util.concurrent.TimeUnit;

public class Example {
    public static void main(String[] args) {
        long start = System.nanoTime();
        long checksum = 0;
        do {
            checksum += countPrimes(20_000);
        } while (System.nanoTime() - start < TimeUnit.SECONDS.toNanos(5));
        System.out.println("Checksum: " + checksum);
    }

    static int countPrimes(int limit) {
        int count = 0;
        for (int n = 2; n < limit; n++) {
            if (isPrime(n)) count++;
        }
        return count;
    }

    static boolean isPrime(int n) {
        for (int divisor = 2; divisor * divisor <= n; divisor++) {
            if (n % divisor == 0) return false;
        }
        return true;
    }
}
