import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

public class dt2 {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate firstDayNextMonth = today.plusMonths(1).withDayOfMonth(1);
        
        // Find first Sunday of next month
        LocalDate firstSunday = firstDayNextMonth.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
        
        // Add 7 days to get second Sunday
        LocalDate secondSunday = firstSunday.plusWeeks(1);
        
        System.out.println("Today: " + today);
        System.out.println("Next Month Second Sunday: " + secondSunday);
    }
}