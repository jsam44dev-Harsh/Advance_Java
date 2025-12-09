// Example to demonstrate Comparator vs Comparable in Java
// -------------------------------------------------------------------------------------------------------------------------------
// Comparable is an interface that defines the natural ordering of objects of a class.
// Objects of a class that implements Comparable can be sorted based on a single attribute defined in the compareTo method.
// -------------------------------------------------------------------------------------------------------------------------------
// Comparator is a logic or interface that helps to sort a collection of objects based on different attributes and your own logic.
// It is more flexible as you can define multiple sorting logics without modifying the class whose objects are being sorted.

import java.util.ArrayList;
// import java.util.Arrays;
// import java.util.Collection;
import java.util.Collections;
// import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student> {// Implementing Comparable interface
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return "Student [name=" + name + ", age=" + age + "]";
    }

    public int compareTo(Student that) {
        if (this.age > that.age)
            return 1;
        else
            return -1;
    }

}

public class comparatorVsComparable {
    public static void main(String[] args) {
        // Comparator<Integer> com = (i, j) -> {
        // if (i % 10 > j % 10)
        // return 1;
        // else
        // return -1;

        // };
        // List<Integer> nums = new ArrayList<>(Arrays.asList(72, 31, 53, 29));
        // Collections.sort(nums, com);
        // System.out.println(nums);

        // Comparator to sort by age ans use of lambda expression (ternary operator can
        // also be used here)
        // ---------------------------------------------------------------------------------------------------------------

        // Comparator<Student> com = (i, j) -> {
        // if (i.age > j.age)
        // return 1;
        // else
        // return -1;

        // };

        List<Student> studs = new ArrayList<>();
        studs.add(new Student("Navin", 21));
        studs.add(new Student("Harsh", 12));
        studs.add(new Student("Parul", 18));
        studs.add(new Student("Kiran", 20));

        // Collections.sort(studs, com);
        Collections.sort(studs);
        for (Student s : studs) {
            System.out.println(s);
        }
    }
}