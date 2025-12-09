// Example of using Stream API 
// the Stream API (introduced in Java 8) provides a modern, functional-style way to process collections and other data sources.
// It allows you to write cleaner, more concise code for operations like filtering, mapping, sorting, and reducing.
// it enables parallel processing and lazy evaluation, improving performance for large datasets.

// This example demonstrates filtering, mapping, and reducing a list of integers.


import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class streamAPI {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4, 7, 2, 8, 1, 7);
        // ----------------------------------------------------------------------------------------------------
        // Using Stream API to filter even numbers, double them, and sum them up
        Stream<Integer> s1 = nums.stream();
        Stream<Integer> s2 = s1.filter(n -> n % 2 == 0);
        Stream<Integer> s3 = s2.map(n -> n * 2);
        int result = s3.reduce(0, (a, b) -> a + b);
        System.out.println(result);

        // ----------------------------------------------------------------------------------------------------
        // More concise way to achieve the same result
        int result2 = nums.stream().filter(n -> n % 2 == 0).map(n -> n * 2).reduce(0, (a, b) -> a + b);
        System.out.println(result2);

        // s3.forEach(n -> System.out.println(n));

        // ---------------------------------------------------------------------------------------------------
        // Brute force way to achieve the same result

        // int sum = 0;
        // for (int n : nums) {
        // if (n % 2 == 0) {
        // sum += n * 2;
        // }
        // }
        // System.out.println(sum);
    }
}
