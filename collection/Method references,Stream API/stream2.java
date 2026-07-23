import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int empNo;
    String name;
    int age;
    String location;
    
    Employee(int empNo, String name, int age, String location) {
        this.empNo = empNo;
        this.name = name;
        this.age = age;
        this.location = location;
    }
    
    void display() {
        System.out.println("EmpNo: " + empNo + ", Name: " + name + ", Age: " + age + ", Location: " + location);
    }
}

public class stream2 {
    public static void main(String[] args) {
        ArrayList<Employee> al = new ArrayList<>();
        
        // 1. Add five Employee objects
        al.add(new Employee(101, "Ravi", 25, "Pune"));
        al.add(new Employee(102, "Sita", 28, "Hyderabad"));
        al.add(new Employee(103, "Kiran", 30, "Pune"));
        al.add(new Employee(104, "Priya", 26, "Bangalore"));
        al.add(new Employee(105, "Amit", 27, "Pune"));
        
        // 2. Filter employees whose location is Pune
        // 3. Store in separate ArrayList and print
        ArrayList<Employee> puneEmployees = al.stream()
                .filter(e -> e.location.equalsIgnoreCase("Pune"))
                .collect(Collectors.toCollection(ArrayList::new));
        
        System.out.println("Employees from Pune:");
        puneEmployees.forEach(Employee::display);
    }
}