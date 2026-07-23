import java.time.LocalDate;

public class dt4 {
    public static void main(String[] args) {
        int year = LocalDate.now().getYear();
        LocalDate date = LocalDate.of(year, 1, 1);
        
        if(date.isLeapYear()) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is NOT a Leap Year");
        }
    }
}