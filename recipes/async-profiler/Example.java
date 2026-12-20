//JAVA 25+

void main() {
    long start = System.nanoTime();
    long checksum = 0;
    do {
        checksum += countPrimes(20_000);
    } while (System.nanoTime() - start < TimeUnit.SECONDS.toNanos(5));
    IO.println("Checksum: " + checksum);
}

int countPrimes(int limit) {
    int count = 0;
    for (int n = 2; n < limit; n++) {
        if (isPrime(n)) count++;
    }
    return count;
}

boolean isPrime(int n) {
    for (int divisor = 2; divisor * divisor <= n; divisor++) {
        if (n % divisor == 0) return false;
    }
    return true;
}
