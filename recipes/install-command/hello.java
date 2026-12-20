//JAVA 25+
//DESCRIPTION Greet someone from your shell

import static java.lang.IO.println;

void main(String[] args) {
    var name = args.length == 0 ? "World" : args[0];
    println("Hello %s!".formatted(name));
}
