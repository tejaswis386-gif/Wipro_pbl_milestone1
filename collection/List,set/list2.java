import java.util.ArrayList;

class Employee {
    int empId;
    String empName;
    String email;
    String gender;
    float salary;
    
    Employee(int empId, String empName, String email, String gender, float salary) {
        this.empId = empId;
        this.empName = empName;
        this.email = email;
        this.gender = gender;
        this.salary = salary;
    }
    
    void GetEmployeeDetails() {
        System.out.println("EmpID: " + empId);
        System.out.println("Name: " + empName);
        System.out.println("Email: " + email);
        System.out.println("Gender: " + gender);
        System.out.println("Salary: " + salary);
    }
}

class EmployeeDB {
    ArrayList<Employee> list = new ArrayList<>();
    
    boolean addEmployee(Employee e) {
        return list.add(e);
    }
    
    boolean deleteEmployee(int empId) {
        for(Employee e : list) {
            if(e.empId == empId) {
                list.remove(e);
                return true;
            }
        }
        return false;
    }
    
    String showPaySlip(int empId) {
        for(Employee e : list) {
            if(e.empId == empId) {
                return "PaySlip for " + e.empName + " : Salary = " + e.salary;
            }
        }
        return "Employee not found";
    }
}

public class list2 {
    public static void main(String[] args) {
        EmployeeDB db = new EmployeeDB();
        
        Employee e1 = new Employee(101, "Ravi", "ravi@mail.com", "Male", 50000);
        Employee e2 = new Employee(102, "Sita", "sita@mail.com", "Female", 60000);
        
        db.addEmployee(e1);
        db.addEmployee(e2);
        
        e1.GetEmployeeDetails();
        System.out.println();
        
        System.out.println(db.showPaySlip(102));
        System.out.println("Deleted: " + db.deleteEmployee(101));
    }
}