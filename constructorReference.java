// Example of Constructor Reference in java.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Student {
    private String name;
    private int age;

    public int getAge() {
        return age;
    }

    public Student(String name) {
        this.name = name;
    }

    public Student() {
    }

    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + "]";
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}

public class constructorReference {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Navin", "Harsh", "John");
        List<Student> students = new ArrayList<>();

        // for (String name : names) {
        // students.add(new Student(name));
        // }

        // use of stream Api
        // students = names.stream().map(name-> new Student(name)).toList();

        // here constructor reference is used
        students = names.stream().map(Student::new).toList();

        System.out.println(students);
    }
}
