// Example of Interface in Java
// This program demonstrates how to define and implement an interface.
// An interface is a reference type in Java, similar to a class, that can contain only constants, method signatures, default methods, static methods, and nested types.
// Interfaces cannot be instantiated—they can only be implemented by classes or extended by other interfaces.
// In this example, interface A is implemented by class B.

interface A {
    int age = 44; // constants are by default public, static and final
    String area = "Mumbai";

    void show(); // methods are by default public and abstract

    void config();
}

// one class can implement multiple interfaces whereas abstract class can extend
// only one abstract class.
interface X {
    void run();
}

// interface can extend another interface
interface Y extends A {
    void display();
}

class B implements X, Y {
    public void show() {
        System.out.println("in show");
    }

    public void config() {
        System.out.println("in config");
    }

    public void run() {
        System.out.println("in run");
    }

    public void display() {
        System.out.println("in display");
    }
}

// The main method creates an instance of class B and uses it to call the
// methods defined in interface A.
public class Interface1 {
    public static void main(String[] args) {
        Y obj = new B();
        obj.show();
        obj.config();
        new B().run(); // calling method of interface X
        obj.display();
        System.out.println(A.age + " : " + A.area);
    }
}

// Note: class - class -> extends
// interface - interface -> extends
// class - interface -> implements