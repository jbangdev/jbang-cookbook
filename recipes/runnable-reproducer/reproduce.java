//JAVA 25+

void main() {
    var left = new BigDecimal("1.0");
    var right = new BigDecimal("1.00");
    var equal = left.equals(right);
    var comparison = left.compareTo(right);

    IO.println("equals: %b".formatted(equal));
    IO.println("compareTo: %d".formatted(comparison));
    if (equal || comparison != 0) {
        throw new IllegalStateException("The documented observation changed");
    }
    IO.println("Reproduced: same numeric value, different scale.");
}
