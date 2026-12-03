//JAVA 17+
//DESCRIPTION Fail a build if required repository files are missing or empty

import java.nio.file.Files;
import java.nio.file.Path;

public class verify {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.err.println("Usage: jbang verify.java <required-file>...");
            System.exit(2);
        }
        boolean failed = false;
        for (String argument : args) {
            Path file = Path.of(argument);
            if (!Files.isRegularFile(file) || Files.size(file) == 0) {
                System.err.println("Missing or empty file: " + argument);
                failed = true;
            } else {
                System.out.println("OK: " + argument);
            }
        }
        if (failed) System.exit(1);
    }
}
