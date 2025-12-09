// Example of Functional Interface in Java
// A functional interface is an interface that contains exactly one abstract method.
// They can have multiple default or static methods, but only one abstract method.
// Functional interfaces are used as the basis for lambda expressions in Java.

// -------------------------------------------------------------------------------------------------------------------
// The @FunctionalInterface annotation is used to indicate that the interface is intended to be a functional interface.
// If the interface contains more than one abstract method, the compiler will generate an error.
// This helps to ensure that the interface is used correctly as a functional interface.
// If you try to add another abstract method to interface A, you will get a compilation error.

@FunctionalInterface
interface A {
    void show();
}

class B implements A {
    public void show() {
        System.out.println("in show");
    }
}

public class functionalInterface {
    public static void main(String[] args) {
        A obj = new B();
        obj.show();
    }
}
