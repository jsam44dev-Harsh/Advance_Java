// Example of a Race Condition in Java
// Race conditions occur when multiple threads access shared data and try to change it at the same time.
// This can lead to inconsistent or incorrect results.
// That's why method should be Thread Safe.
// Thread safe means that the method can safely be called by multiple threads at the same time without causing any problems.
// One way to make a method thread safe is to use synchronization.

// 	Uses the synchronized keyword (or Lock objects) to ensure that only one thread can execute a critical section of code or method 
//  at a time, providing exclusive access to shared resources.
class counter {
    int count;

    public synchronized void increment() {
        count++;
    }
}

public class raceCondition {
    public static void main(String[] args) throws InterruptedException {
        // InterruptedException is thrown when a thread is interrupted while it's
        // waiting, sleeping, or otherwise occupied.

        counter c = new counter();
        Runnable obj1 = () -> {
            for (int i = 0; i < 10000; i++) {
                c.increment();
            }
        };
        Runnable obj2 = () -> {
            for (int i = 0; i < 10000; i++) {
                c.increment();
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        // join threads to ensure they complete before printing the result
        t1.join(); // wait for thread t1 to finish
        t2.join(); // wait for thread t2 to finish
        System.out.println(c.count);
    }
}
