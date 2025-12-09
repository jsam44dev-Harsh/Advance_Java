
// Example of Optional Class in java
// Optional<T> is a container object used to represent the possible absence of a value without using null.
// It was introduced in Java 8 to help avoid NullPointerException and encourage clearer, more expressive code.
// Avoid null checks scattered throughout code
// Make APIs clearer by expressing when a value might not exist
// Encourage functional-style operations (map, flatMap, filter, etc.)

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class optionalClass {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Navin", "Laxmi", "John", "Kishor");

        // String name = names.stream().filter(str ->
        // str.contains("x")).findFirst().orElse("Not Found");

        Optional<String> name = names.stream().filter(str -> str.contains("x")).findFirst();

        System.out.println(name.get());
    }
}
