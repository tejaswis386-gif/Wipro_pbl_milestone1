import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class dt3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Joining Date [YYYY-MM-DD]: ");
        String input = sc.nextLine();
        LocalDate joiningDate = LocalDate.parse(input);
        
        LocalDate today = LocalDate.now();
        
        Period experience = Period.between(joiningDate, today);
        
        System.out.println("Experience in Wipro:");
        System.out.println("Years: " + experience.getYears());
        System.out.println("Months: " + experience.getMonths());
        System.out.println("Days: " + experience.getDays());
        
        sc.close();
    }
}