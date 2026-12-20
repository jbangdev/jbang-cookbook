//JAVA 25+
//DESCRIPTION Fail a build if required repository files are missing or empty

void main(String[] args) throws Exception {
    if (args.length == 0) {
        System.err.println("Usage: jbang verify.java <required-file>...");
        System.exit(2);
    }
    var failed = false;
    for (var argument : args) {
        var file = Path.of(argument);
        if (!Files.isRegularFile(file) || Files.size(file) == 0) {
            System.err.println("Missing or empty file: %s".formatted(argument));
            failed = true;
        } else {
            IO.println("OK: %s".formatted(argument));
        }
    }
    if (failed) System.exit(1);
}
