//JAVA 25+

void main() {
    var left = new BigDecimal("1.0");
    var right = new BigDecimal("1.00");
    boolean equal = left.equals(right);
    int comparison = left.compareTo(right);

    IO.println("equals: " + equal);
    IO.println("compareTo: " + comparison);
    if (equal || comparison != 0) {
        throw new IllegalStateException("The documented observation changed");
    }
    IO.println("Reproduced: same numeric value, different scale.");
}
