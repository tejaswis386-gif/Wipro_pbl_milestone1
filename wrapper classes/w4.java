class Employee implements Cloneable {
    String name;
    int id;
    Employee(String name, int id) { this.name = name; this.id = id; }
    
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    
    public String toString() { return name + " - " + id; }
}

public class w4 {
    public static void main(String[] args) throws CloneNotSupportedException {
        Employee e1 = new Employee("Ravi", 101);
        Employee e2 = (Employee) e1.clone();
        e1.name = "Kiran";
        System.out.println("Original: " + e1);
        System.out.println("Clone: " + e2);
    }
}