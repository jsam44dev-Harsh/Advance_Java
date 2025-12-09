// Demonstration of an anonymous inner class in Java
// An anonymous inner class is defined and instantiated in a single expression.
// It is often used to override methods of a class.

// -------------------------------------------------------------------------------------------------------------

class A {
    void display() {
        System.out.println("Inside class A");
    }
}

public class anonymousInnerClass {
    public static void main(String[] args) {
        // Here, we create an anonymous inner class that extends class A and overrides
        // its display method.
        A obj = new A() {
            void display() {
                System.out.println("Inside anonymous inner class");
            }
        };
        // When we call the display method, it executes the overridden version in the
        // anonymous inner class.
        obj.display();
    }
}
