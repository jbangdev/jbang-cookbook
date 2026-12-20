//JAVA 25+
//DESCRIPTION Fail a build if required repository files are missing or empty

import static java.lang.IO.println;
import static java.lang.System.err;

void main(String[] args) throws Exception {
    if (args.length == 0) {
        err.println("Usage: jbang verify.java <required-file>...");
        System.exit(2);
    }
    var failed = false;
    for (var argument : args) {
        var file = Path.of(argument);
        if (!Files.isRegularFile(file) || Files.size(file) == 0) {
            err.println("Missing or empty file: %s".formatted(argument));
            failed = true;
        } else {
            println("OK: %s".formatted(argument));
        }
    }
    if (failed) System.exit(1);
}
