//JAVA 25+
//DESCRIPTION Greet someone using a catalog alias

import static java.lang.IO.println;

void main(String[] args) {
    var name = args.length == 0 ? "World" : args[0];
    println("Hello %s!".formatted(name));
}
