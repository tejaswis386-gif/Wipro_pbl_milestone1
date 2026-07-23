
import java.io.*;
import java.util.*;


public class Project4 {
    class Employee {
    int id;
    String name;
    int age;
    double salary;
}

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("Main Menu");
            System.out.println("1. Add an Employee");
            System.out.println("2. Display All");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    FileWriter fw =
                            new FileWriter("employee.txt", true);

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.next();

                    System.out.print("Enter Employee Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Employee Salary: ");
                    double salary = sc.nextDouble();

                    fw.write(id + " "
                            + name + " "
                            + age + " "
                            + salary + "\n");

                    fw.close();

                    break;

                case 2:

                    BufferedReader br =
                            new BufferedReader(
                                    new FileReader("employee.txt"));

                    String line;

                    System.out.println("-----Report-----");

                    while((line = br.readLine()) != null) {
                        System.out.println(line);
                    }

                    System.out.println("-----End of Report-----");

                    br.close();

                    break;

                case 3:

                    System.out.println("Thank You");
                    System.exit(0);
            }
        }
    }
}