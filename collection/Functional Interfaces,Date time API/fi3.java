import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class fi3 {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>(Arrays.asList(
            "madam", "java", "level", "hello", "radar", 
            "world", "noon", "test", "wow", "code"
        ));
        
        // Predicate to check palindrome
        Predicate<String> pred = s -> {
            String rev = new StringBuilder(s).reverse().toString();
            return s.equals(rev);
        };
        
        ArrayList<String> palindromes = al.stream()
                .filter(pred)
                .collect(Collectors.toCollection(ArrayList::new));
        
        System.out.println("Original: " + al);
        System.out.println("Palindromes: " + palindromes);
    }
}