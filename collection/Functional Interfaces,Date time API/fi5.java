import java.util.*;
import java.util.function.Predicate;

public class fi5 {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(1,2,3,4,5,9,10,16,20,25));
        
        // Predicate to check perfect square
        Predicate<Integer> pred = n -> {
            int sqrt = (int)Math.sqrt(n);
            return sqrt * sqrt == n;
        };
        
        System.out.println("Original: " + al);
        System.out.print("Perfect Squares: ");
        al.stream().filter(pred).forEach(n -> System.out.print(n + " "));
    }
}