//JAVA 25+

void main(String[] args) {
    var name = args.length == 0 ? "container" : args[0];
    IO.println("Hello %s!".formatted(name));
}
