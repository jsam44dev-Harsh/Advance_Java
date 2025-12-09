// Example of using Runnable interface with lambda expressions to create threads
// Runnable is a functional interface with a single abstract method run()
// Here we have used lambda expressions to provide the implementation of the run() method and anonymous inner class

public class runnable {
    public static void main(String[] args) {
        Runnable obj1 = () -> { // Using lambda expression to implement run() method
            for (int i = 0; i < 5; i++) {
                System.out.println("hi");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        Runnable obj2 = () -> { // Using lambda expression to implement run() method
            for (int i = 0; i < 5; i++) {
                System.out.println("hello");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        // Here obj1 and obj2 are runnable references variables

        Thread t1 = new Thread(obj1); // Creating thread and passing Runnable object
        Thread t2 = new Thread(obj2); // Creating thread and passing Runnable object
        t1.start();
        t2.start();
    }
}
