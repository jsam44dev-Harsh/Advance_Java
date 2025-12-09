// Example of exception handling in Java
//---------------------------------------------------------------------------------------------------------

// If an exception occurs in the try block, control is transferred to the catch block.
// If no exception occurs, the catch block is skipped.
// This prevents the program from crashing and allows for graceful error handling.
// In this example, we attempt to divide by zero, which will throw an ArithmeticException.
// The catch block catches the exception and prints an error message instead of terminating the program.

public class exceptionHandling {
    public static void main(String[] args) {
        int i = 0;
        int j = 2;
        int[] nums = new int[5];
        // String str = null;

        // multiple catch blocks can be used to handle different types of exceptions
        // but the order of catch blocks matters
        // try block only checks for exceptions, it does not handle them
        // after one exception is caught, the rest of the try block is skipped
        try {

            i = 18 / j;
            // System.out.println(str.length());
            System.out.println(nums[1]);
            System.out.println(nums[5]);

        } catch (ArithmeticException e) {
            System.out.println("cannot divide by zero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds");
        } catch (Exception e) {
            System.out.println("something wend wrong....." + e);
        }

        System.out.println(i);
        System.out.println("End of the program");
    }
}