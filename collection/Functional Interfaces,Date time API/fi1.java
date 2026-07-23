import java.util.*;
import java.util.function.Function;

class Employee {
    int id;
    String name;
    String location;
    double salary;
    
    Employee(int id, String name, String location, double salary) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.salary = salary;
    }
}

public class fi1 {
    public static void main(String[] args) {
        ArrayList<Employee> al = new ArrayList<>();
        al.add(new Employee(101, "Ravi", "Hyderabad", 50000));
        al.add(new Employee(102, "Sita", "Pune", 60000));
        al.add(new Employee(103, "Kiran", "Bangalore", 55000));
        al.add(new Employee(104, "Priya", "Chennai", 48000));
        al.add(new Employee(105, "Amit", "Delhi", 52000));
        
        // Function to extract location
        Function<Employee, String> func = e -> e.location;
        
        ArrayList<String> locations = new ArrayList<>();
        al.forEach(e -> locations.add(func.apply(e)));
        
        System.out.println("Employee Locations: " + locations);
    }
}