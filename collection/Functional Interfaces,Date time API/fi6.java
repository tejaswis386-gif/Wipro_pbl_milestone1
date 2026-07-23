import java.util.*;
import java.util.function.Consumer;

public class fi6 {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>(Arrays.asList(
            "java", "python", "c", "html", "css", 
            "sql", "kotlin", "go", "rust", "php"
        ));
        
        System.out.println("Before: " + al);
        
        // Consumer to reverse and update
        Consumer<String> consumer = s -> {
            int index = al.indexOf(s);
            al.set(index, new StringBuilder(s).reverse().toString());
        };
        
        al.forEach(consumer);
        System.out.println("After: " + al);
    }
}