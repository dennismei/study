// preview API and is disabled by default
import static java.lang.StringTemplate.STR;

public class Main {
    public static void main(String[] args) {
        // Previous methods to compose a String was either hard to read or verbose.
        // String Templates is trying to solve that problem by providing an interpolation like method.
        String word = "world";
        String message = STR."'Hello, \{word}!'";

        // Unfortunately, String interpolation has been withdrawn multiple times after the first preview.
        // Currently, as of Java 26, there is no definite implementation as it's syntax was unusual.
    }
}