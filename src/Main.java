import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    String group;
    double gpa;

    Student(String name, String group, double gpa) {
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }

    public String toString() {
        return name + " (" + group + ", GPA=" + gpa + ")";
    }
}

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(3,6,2,8,5,6,8,10);
        List<String> words = Arrays.asList("apple","banana","avocado","grape","apple");

        List<Student> students = Arrays.asList(
                new Student("Aliya","SE1",3.8),
                new Student("Dana","SE1",3.2),
                new Student("Amir","SE2",3.9),
                new Student("Aijan","SE2",2.9),
                new Student("Bek","SE1",3.6)
        );

        // even numbers
        List<Integer> even = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();
        System.out.println("Even numbers: " + even);

        // uppercase
        List<String> upper = words.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println("Uppercase: " + upper);

        // count starting with 'a'
        long count = words.stream()
                .filter(w -> w.startsWith("a"))
                .count();
        System.out.println("Start with a: " + count);

        // sort descending
        List<Integer> desc = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("Descending: " + desc);

        // max and min
        int max = numbers.stream().max(Integer::compare).get();
        int min = numbers.stream().min(Integer::compare).get();
        System.out.println("Max: " + max + " Min: " + min);

        // remove duplicates
        List<Integer> unique = numbers.stream()
                .distinct()
                .toList();
        System.out.println("Unique numbers: " + unique);

        // join strings
        String joined = words.stream()
                .collect(Collectors.joining(", "));
        System.out.println("Joined: " + joined);

        // group students by group
        Map<String,List<Student>> grouped =
                students.stream()
                        .collect(Collectors.groupingBy(s -> s.group));
        System.out.println("Grouped students: " + grouped);

        // average GPA
        double avg = students.stream()
                .mapToDouble(s -> s.gpa)
                .average()
                .orElse(0);
        System.out.println("Average GPA: " + avg);

        // first 3 students GPA > 3.5
        List<Student> top = students.stream()
                .filter(s -> s.gpa > 3.5)
                .limit(3)
                .toList();
        System.out.println("Top students: " + top);

        // count GPA > 3.5
        long high = students.stream()
                .filter(s -> s.gpa > 3.5)
                .count();
        System.out.println("Students GPA > 3.5: " + high);

    }
}