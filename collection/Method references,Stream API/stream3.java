import java.util.*;
import java.util.stream.Collectors;

class Student {
    int rollNo;
    String name;
    int mark;
    
    Student(int rollNo, String name, int mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.mark = mark;
    }
}

public class stream3{
    public static void main(String[] args) {
        ArrayList<Student> al = new ArrayList<>();
        
        // 1. Add five Student objects
        al.add(new Student(1, "Ravi", 75));
        al.add(new Student(2, "Sita", 45));
        al.add(new Student(3, "Kiran", 82));
        al.add(new Student(4, "Priya", 38));
        al.add(new Student(5, "Amit", 90));
        
        // 2. Filter students who cleared with minimum 50 marks
        // 3. Get count
        long count = al.stream()
                .filter(s -> s.mark >= 50)
                .count();
        
        System.out.println("Total Students: " + al.size());
        System.out.println("Number of students who cleared: " + count);
        
        System.out.println("\nPassed Students:");
        al.stream()
          .filter(s -> s.mark >= 50)
          .forEach(s -> System.out.println(s.rollNo + " - " + s.name + " - " + s.mark));
    }
}