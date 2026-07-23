import java.io.*;
import java.util.Date;

// Step 1: Serializable class
class Employee implements Serializable {
    private String name;
    private Date dateOfBirth;
    private String department;
    private String designation;
    private double salary;
    
    // No-arg constructor
    public Employee() {}
    
    // Parameterized constructor
    public Employee(String name, Date dateOfBirth, String department, String designation, double salary) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
    }
    
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    
    public String toString() {
        return "Name: " + name + "\nDOB: " + dateOfBirth + "\nDept: " + department 
             + "\nDesignation: " + designation + "\nSalary: " + salary;
    }
}

public class IO4 {
    public static void main(String[] args) {
        // Create Employee object
        Employee emp = new Employee("Ravi Kumar", new Date(), "IT", "Developer", 75000.0);
        
        // Serialization - object ni file lo save cheyadam
        try {
            FileOutputStream fos = new FileOutputStream("data");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(emp);
            oos.close();
            fos.close();
            System.out.println("Object serialized and saved to data file");
        } catch(IOException e) {
            e.printStackTrace();
        }
        
        // Deserialization - file nundi object ni chadavadam
        try {
            FileInputStream fis = new FileInputStream("data");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Employee emp2 = (Employee) ois.readObject();
            ois.close();
            fis.close();
            
            System.out.println("\nDeserialized Employee Object:");
            System.out.println(emp2);
        } catch(IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}