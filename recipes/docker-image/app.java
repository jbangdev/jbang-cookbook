//JAVA 25+

import static java.lang.IO.println;

void main(String[] args) {
    var name = args.length == 0 ? "container" : args[0];
    println("Hello %s!".formatted(name));
}
