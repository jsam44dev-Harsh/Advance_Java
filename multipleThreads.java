// Example of multiple threads in Java

// A thread is a lightweight subprocess, the smallest unit of processing that can be scheduled by an operating system.
// Each thread has its own call stack but shares memory and resources with other threads within the same process.
// Threads are used to perform multiple tasks concurrently within a single program, improving efficiency and performance.
// In Java, threads can be created by extending the Thread class or implementing the Runnable interface.

// Multi threading is a Java feature that allows concurrent execution of two or more threads for maximum utilization of CPU.
// This means that multiple threads can run simultaneously, making the program more efficient and responsive.

class A extends Thread {
    public void run() { // run() method is created to define the code that constitutes the new thread.
        for (int i = 0; i < 50; i++) {
            System.out.println("in A");
        }
    }
}
// Every start() method must have a run() method associated with it.

class B extends Thread {
    public void run() {
        for (int i = 0; i < 50; i++) {
            System.out.println("in B class");
        }
    }
}

public class multipleThreads {
    public static void main(String[] args) {
        A obj1 = new A();
        B obj2 = new B();
        obj1.start(); // here start() method is used to start the execution of the thread.
        obj2.start();
    }
}
