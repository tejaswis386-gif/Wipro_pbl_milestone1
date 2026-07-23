import java.util.*;
import java.util.function.Consumer;

public class fi7 {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
        
        // Consumer to check odd/even
        Consumer<Integer> consumer = n -> {
            if(n % 2 == 0)
                System.out.println(n + " even");
            else
                System.out.println(n + " odd");
        };
        
        al.forEach(consumer);
    }
}