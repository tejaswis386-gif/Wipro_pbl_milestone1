import java.util.*;

public class le3 {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();
        
        al.add("Java");
        al.add("Python");
        al.add("C");
        al.add("HTML");
        al.add("CSS");
        al.add("JavaScript");
        al.add("SQL");
        al.add("Kotlin");
        al.add("Go");
        al.add("Rust");
        
        System.out.println("All Words: " + al);
        System.out.println("Words with Odd Length:");
        
        // Lambda to filter odd length
        al.forEach(s -> {
            if(s.length() % 2 != 0) {
                System.out.println(s + " - Length: " + s.length());
            }
        });
    }
}