//JAVA 25+

import static java.lang.IO.println;

void main() {
    var left = new BigDecimal("1.0");
    var right = new BigDecimal("1.00");
    var equal = left.equals(right);
    var comparison = left.compareTo(right);

    println("equals: %b".formatted(equal));
    println("compareTo: %d".formatted(comparison));
    if (equal || comparison != 0) {
        throw new IllegalStateException("The documented observation changed");
    }
    println("Reproduced: same numeric value, different scale.");
}
