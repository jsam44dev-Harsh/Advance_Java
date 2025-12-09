// Example of Enum in Java

// An enum (short for enumeration) is a special data type that enables a variable to be a set of predefined constants.
// The enum in this example represents different statuses: Running, Failed, Pending, and Success.
// Enums provide type safety and can have methods and fields, but in this simple example, we just define the constants.

// Each enum constant is separated by a comma, and the list ends with a semicolon.
// Enums implicitly extend java.lang.Enum class and cannot extend other classes.

enum Status {
    Running, Failed, Pending, Success;
}

public class enum1 {
    public static void main(String[] args) {
        Status s = Status.Running;
        // System.out.println("Current Status: " + s);
        // System.out.println(s.ordinal());

        // Status[] ss = Status.values();
        // for (Status st : ss) {
        // System.out.println(st + " at index " + st.ordinal());
        // }

        // ----------------------------------------------------------------------------------------------------------------
        // The main method creates an instance of the Status enum and demonstrates how
        // to use it in conditional statements.
        // Enums can be used in switch statements and have built-in methods like
        // ordinal() and values().

        // ----------------------------------------------------------------------------------------------------------------
        switch (s) {
            case Running:
                System.out.println("Status is Running");
                break;
            case Failed:
                System.out.println("Status is Failed");
                break;
            case Pending:
                System.out.println("Status is Pending");
                break;
            case Success:
                System.out.println("Status is Success");
                break;
        }
        // ----------------------------------------------------------------------------------------------------------------
        if (s == Status.Running) {
            System.out.println("Status is Running");
        } else if (s == Status.Failed) {
            System.out.println("Status is Failed");
        } else if (s == Status.Pending) {
            System.out.println("Status is Pending");
        } else {
            System.out.println("Status is Success");
        }
    }
}
