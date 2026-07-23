import java.util.*;
import java.util.function.Predicate;

class Emp {
    private int id;
    private String name;
    private double salary;
    
    Emp(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    
    public double getSalary() { return salary; }
    public String getName() { return name; }
}

public class fi4 {
    public static void main(String[] args) {
        ArrayList<Emp> al = new ArrayList<>();
        al.add(new Emp(101, "Ravi", 8000));
        al.add(new Emp(102, "Sita", 12000));
        al.add(new Emp(103, "Kiran", 9500));
        al.add(new Emp(104, "Priya", 15000));
        al.add(new Emp(105, "Amit", 7000));
        
        // Predicate: salary < 10000
        Predicate<Emp> pred = e -> e.getSalary() < 10000;
        
        System.out.println("Employees with salary < 10000:");
        al.stream()
          .filter(pred)
          .forEach(e -> System.out.println(e.getName()));
    }
}