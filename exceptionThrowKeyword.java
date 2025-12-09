// Example of throw keyword in Java
// throw keyword is used to explicitly throw an exception from a method or any block of code.
// It is mainly used to throw custom exceptions.
// Here, we are throwing an ArithmeticException when the value of j is zero.

public class exceptionThrowKeyword {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;

        try {
            j = 18 / i;
            if (j == 0)
                throw new ArithmeticException("I dont want to print zero");// new ojbect is created

        } catch (ArithmeticException e) {
            j = 18 / 1;
            System.out.println(e);
            System.out.println("That's the default output " + j);
        } catch (Exception e) {
            System.out.println("Something went wrong");
        }
        // System.out.println(j);
    }
}