import java.util.Vector;
import java.util.Iterator;
import java.util.Enumeration;

class Employee {
    int empId;
    String empName;
    Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }
    public String toString() {
        return "EmpID: " + empId + ", Name: " + empName;
    }
}

public class list7 {
    public static void main(String[] args) {
        Vector<Employee> vec = new Vector<>();
        
        vec.add(new Employee(101, "Ravi"));
        vec.add(new Employee(102, "Sita"));
        vec.add(new Employee(103, "Kiran"));
        
        System.out.println("Using Iterator:");
        Iterator<Employee> itr = vec.iterator();
        while(itr.hasNext()) {
            System.out.println(itr.next());
        }
        
        System.out.println("\nUsing Enumeration:");
        Enumeration<Employee> e = vec.elements();
        while(e.hasMoreElements()) {
            System.out.println(e.nextElement());
        }
    }
}