// Example of Paralle Stream in java
// A Java Stream that processes its elements concurrently by splitting the work into multiple tasks and executing them on the JVM's ForkJoinPool.
// It enables data-parallel operations so elements can be processed in multiple threads rather than a single sequential thread.
// How it works

// Splitting: The stream's source is partitioned into chunks (using the stream's Spliterator).
// Execution: Chunks are processed in parallel on threads from ForkJoinPool.commonPool().
// Combining: Partial results from each chunk are combined according to the stream operation's reduction/collector logic.

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class parallelStream {
    public static void main(String[] args) {
        int size = 10_000;
        List<Integer> nums = new ArrayList<>(10000);
        Random ran = new Random();
        for (int i = 1; i <= size; i++) {
            nums.add(ran.nextInt(100));
        }

        long startSeq = System.currentTimeMillis(); // gives the current time in milliseconds.
        // int sum = nums.stream().map(i -> i * 2).reduce(0, (c, e) -> c + e);
        int sum = nums.stream().map(i -> {
            try { // to give some delay to see proper time difference
                Thread.sleep(1);
            } catch (Exception e) {
            }
            return i * 2;
        }).mapToInt(i -> i).sum();
        long endSeq = System.currentTimeMillis();

        long startPara = System.currentTimeMillis();
        int sum1 = nums.parallelStream().map(i -> {
            try {
                Thread.sleep(1);
            } catch (Exception e) {
            }
            return i * 2;
        }).mapToInt(i -> i).sum();
        long endPara = System.currentTimeMillis();

        System.out.println(sum + " " + sum1);
        System.out.println("Seq: " + (endSeq - startSeq));
        System.out.println("Para: " + (endPara - startPara));
        // System.out.println(nums);
    }
}
