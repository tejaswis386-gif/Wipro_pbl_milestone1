import java.util.*;

class Employee {

    private String firstName;
    private String lastName;
    private long mobileNumber;
    private String email;
    private String address;

    public Employee(String firstName, String lastName,
                    long mobileNumber, String email, String address) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.address = address;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public long getMobileNumber() {
        return mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }
}

public class Project5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Employee> employeeList = new ArrayList<Employee>();

        System.out.println("Enter the Number of Employees");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("Enter Employee " + (i + 1) + " Details:");

            System.out.println("Enter the Firstname");
            String firstName = sc.nextLine();

            System.out.println("Enter the Lastname");
            String lastName = sc.nextLine();

            System.out.println("Enter the Mobile");
            long mobile = Long.parseLong(sc.nextLine());

            System.out.println("Enter the Email");
            String email = sc.nextLine();

            System.out.println("Enter the Address");
            String address = sc.nextLine();

            employeeList.add(
                new Employee(firstName, lastName,
                             mobile, email, address)
            );
        }

        Collections.sort(employeeList,
            new Comparator<Employee>() {

                public int compare(Employee e1, Employee e2) {
                    return e1.getFirstName()
                             .compareToIgnoreCase(e2.getFirstName());
                }
            });

        System.out.println("\nEmployee List:\n");

        System.out.printf(
            "%-15s %-15s %-15s %-30s %-15s%n",
            "FirstName",
            "SecondName",
            "MobileNumber",
            "Email",
            "Address"
        );

        for (Employee e : employeeList) {

            System.out.printf(
                "%-15s %-15s %-15d %-30s %-15s%n",
                e.getFirstName(),
                e.getLastName(),
                e.getMobileNumber(),
                e.getEmail(),
                e.getAddress()
            );
        }

        sc.close();
    }
}