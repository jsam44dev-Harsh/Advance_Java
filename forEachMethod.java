// Example of forEach method in Java Collections
// The forEach method is used to iterate over each element in a collection
// and perform a specified action on each element.
// It takes a Consumer functional interface as an argument, which defines the action to be performed.
// This method is commonly used with lambda expressions for concise and readable code.

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class forEachMethod {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4, 7, 2, 8, 1, 7);
        // Different ways to printt the List
        // ------------------------------------------

        // System.out.println(nums);
        // for (int i = 0; i < nums.size(); i++) {
        // System.out.println(nums.get(i));
        // }

        // ------------------------------------------
        // for (Integer num : nums) {
        // System.out.println(num);
        // }
        // ------------------------------------------

        // Here Consumer is a functional interface which has only one abstract
        // method(void accept(T))
        // ----------------------------------------------------------------------------------------------------
        // Consumer<Integer> con = new Consumer<Integer>() {

        // public void accept(Integer t) {
        // System.out.println(t);
        // }
        // };
        // nums.forEach(con);

        // ------------------------------------------

        Consumer<Integer> cons = t -> System.out.println(t);
        nums.forEach(cons);

        // ------------------------------------------
        // nums.forEach(num -> System.out.println(num));
    }

}
