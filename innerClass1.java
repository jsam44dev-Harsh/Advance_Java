// Example of Inner Class in Java
// This program demonstrates how to define and use an inner class.
// An inner class is a class defined within another class.
// In this example, class B is an inner class of class A.
// The main method creates an instance of class A and then uses it to create an instance of the inner class B.

class A { // A cannot be static, it can only be public, abstract, final.
    public void show() {
        System.out.println("Inside class A");
    }

    class B { // B can be static or non-static
        public void config() {
            System.out.println("Inside class B");
        }
    }
}

public class innerClass1 {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();
        // A.B obj1 = new A.B(); // This only works if B is a static inner class
        A.B obj1 = obj.new B(); // to create object of class B, we need to use the object of class A
        obj1.config();
        // obj1.show(); // Check the note below
    }
}

// Note : A non-static inner class (B) can access outer class (A)'s methods only
// from inside its own methods.
// Example:
// class B {
// public void config() {
// System.out.println("Inside class B");
// show(); // This works because show() is called from inside config() method of
// class B and it is most direct way to access outer class method.
// }
// }