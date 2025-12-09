// Example demonstrating thread priority and sleep in Java
// thread priority is a hint to the thread scheduler about the relative importance of threads.
// Higher priority threads are more likely to be chosen for execution before lower priority threads.
// However, thread scheduling is platform-dependent and not guaranteed.
// The sleep() method is used to pause the execution of a thread for a specified period, allowing other threads to execute.

class A extends Thread {
    public void run() {
        for (int i = 0; i < 50; i++) {
            System.out.println("in A");
            try { // always handle InterruptedException when using sleep()
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class B extends Thread {
    public void run() {
        for (int i = 0; i < 50; i++) {
            System.out.println("in B class");
            try { // always handle InterruptedException when using sleep()
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class threadPriorityandSleep {
    public static void main(String[] args) {
        A obj1 = new A();
        B obj2 = new B();
        // obj2.setPriority(Thread.MAX_PRIORITY); // Setting higher priority to thread B

        // here Thread. is a class and MAX_PRIORITY is a static variable of Thread class
        // whose value is 10.
        // By default, threads have a priority of 5 (Thread.NORM_PRIORITY).
        obj1.start();
        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        obj2.start();
    }
}
