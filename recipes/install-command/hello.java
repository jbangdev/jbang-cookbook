//JAVA 25+
//DESCRIPTION Greet someone from your shell

void main(String[] args) {
    var name = args.length == 0 ? "World" : args[0];
    IO.println("Hello %s!".formatted(name));
}
