// Example of a lambda expressions in Java
// A lambda expression is a short block of code which takes in parameters and returns a value.
// Lambda expressions are similar to methods, but they do not need a name and they can be implemented right in the body of a method.
// They are used primarily to define the implementation of a functional interface.

// -------------------------------------------------------------------------------------------------------------------
@FunctionalInterface
interface X {
    // void show();
    // void show(int i);
    int show(int i, int j);
}

public class lambdaExpression {
    public static void main(String[] args) {
        // Different ways to implement the show method using lambda expressions
        // ---------------------------------------------------------------------------------------------------
        // X obj = () -> {
        // System.out.println("in show");
        // };
        // ---------------------------------------------------------------------------------------------------
        // X obj = (int i) -> {
        // System.out.println("in show " + i);
        // };

        // ---------------------------------------------------------------------------------------------------
        // X obj = i,j -> System.out.println("in show " + i);

        // ---------------------------------------------------------------------------------------------------
        X obj = (i, j) -> i + j; // no need to specify the data type of parameters and return statement for
                                 // single line.

        obj.show(5, 8);
        System.out.println(obj.show(5, 8));
    }
}
