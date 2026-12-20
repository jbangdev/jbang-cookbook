//JAVA 25+
//DESCRIPTION Greet someone using a catalog alias

void main(String[] args) {
    var name = args.length == 0 ? "World" : args[0];
    IO.println("Hello %s!".formatted(name));
}
