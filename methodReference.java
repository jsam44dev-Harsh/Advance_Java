
// Example of Method Reference in java
// a concise way to refer to existing methods without explicitly writing a lambda expression.
// A method reference is shorthand for a lambda that simply calls an existing method.
import java.util.Arrays;
import java.util.List;

public class methodReference {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Navin", "John", "Harsh");

        // List<String> uNames = names.stream().map(str -> str.toUpperCase()).toList();

        List<String> uNames = names.stream().map(String::toUpperCase).toList();

        // System.out.println(uNames);

        uNames.forEach(System.out::println);
    }
}
