// Example of Exception Handling with Custom Exception in Java
// Creating a custom exception class named NavinException that extends the built-in Exception class.
// To throw custom exception we need to create a constructor that calls the superclass constructor.

class NavinException extends Exception {
    NavinException(String str) {
        super(str);
    }
}

public class customException {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;

        try {
            j = 18 / i;
            if (j == 0)
                throw new NavinException("I dont want to print zero");

        } catch (NavinException e) {
            j = 18 / 1;
            System.out.println(e.getMessage());
            System.out.println("That's the default output: " + j);
        } catch (Exception e) {
            System.out.println("Something went wrong");
        }
    }
}
