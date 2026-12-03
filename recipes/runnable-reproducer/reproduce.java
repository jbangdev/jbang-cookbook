//JAVA 17+

import java.math.BigDecimal;

public class reproduce {
    public static void main(String[] args) {
        var left = new BigDecimal("1.0");
        var right = new BigDecimal("1.00");
        boolean equal = left.equals(right);
        int comparison = left.compareTo(right);

        System.out.println("equals: " + equal);
        System.out.println("compareTo: " + comparison);
        if (equal || comparison != 0) {
            throw new IllegalStateException("The documented observation changed");
        }
        System.out.println("Reproduced: same numeric value, different scale.");
    }
}
