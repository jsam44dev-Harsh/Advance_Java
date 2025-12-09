// Example of an abstract anonymous inner class in Java

abstract class A {
    abstract void show();
}

public class abstractAnonymousInnerClass {
    public static void main(String[] args) {
        A obj = new A() {
            void show() {
                System.out.println("This is an abstract anonymous inner class");
            }
        };
        obj.show();
    }

}