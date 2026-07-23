import java.util.Optional;

// Custom Exception
class InvalidEmployeeException extends RuntimeException {
    InvalidEmployeeException(String msg) {
        super(msg);
    }
}

class Employee {
    String name;
    Employee(String name) {
        this.name = name;
    }
}

public class oc3 {
    public static void main(String[] args) {
        Employee emp = null; // test kosam null
        // Employee emp = new Employee("Ravi"); // value unte error radu

        Optional<Employee> opt = Optional.ofNullable(emp);
        
        // null aithe InvalidEmployeeException throw chestundi
        Employee e = opt.orElseThrow(() -> new InvalidEmployeeException("InvalidEmployeeException"));
        
        System.out.println("Employee Name: " + e.name);
    }
}