// Abstract method can only be defined in an abstract class

abstract class Car {
    public abstract void drive();

    public void start() {
        System.out.println("Car is starting");
    }
}

// Subclass must implement the abstract method of the abstract class
class WagonR extends Car {
    public void drive() {
        System.out.println("WagonR is driving");
    }
}

class abstract1 {
    public static void main(String[] args) {
        Car obj = new WagonR(); // object of abstract class cannot be created directly
        obj.start();
        obj.drive();
    }
}