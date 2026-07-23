import java.util.*;
import java.util.function.Function;

public class fi2 {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
        
        // Function to calculate sum
        Function<ArrayList<Integer>, Integer> func = list -> {
            int sum = 0;
            for(int n : list) sum += n;
            return sum;
        };
        
        int result = func.apply(al);
        System.out.println("List: " + al);
        System.out.println("Sum: " + result);
    }
}