//JAVA 25+

import static java.lang.IO.println;

void main() {
    var start = System.nanoTime();
    var checksum = 0L;
    do {
        checksum += countPrimes(20_000);
    } while (System.nanoTime() - start < TimeUnit.SECONDS.toNanos(5));
    println("Checksum: %d".formatted(checksum));
}

int countPrimes(int limit) {
    var count = 0;
    for (var n = 2; n < limit; n++) {
        if (isPrime(n)) count++;
    }
    return count;
}

boolean isPrime(int n) {
    for (var divisor = 2; divisor * divisor <= n; divisor++) {
        if (n % divisor == 0) return false;
    }
    return true;
}
