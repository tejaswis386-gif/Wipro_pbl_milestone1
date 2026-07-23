import java.util.*;
import java.util.stream.Collectors;

public class stream1 {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        
        // Add some numbers
        al.add(10);
        al.add(-4);
        al.add(7);
        al.add(-8);
        al.add(3);
        al.add(-2);
        al.add(0);
        al.add(-6);
        
        System.out.println("Original List: " + al);
        
        // 1. Filter negative even numbers
        // 2. Store in new ArrayList
        ArrayList<Integer> result = al.stream()
                .filter(n -> n < 0 && n % 2 == 0)
                .collect(Collectors.toCollection(ArrayList::new));
        
        // 3. Print the ArrayList elements
        System.out.println("Negative Even Numbers: " + result);
    }
}