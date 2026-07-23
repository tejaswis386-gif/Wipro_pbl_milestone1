import java.util.TreeSet;
import java.util.Iterator;
import java.util.Collections;

public class set3 {
    public static void main(String[] args) {
        TreeSet<String> ts = new TreeSet<>();
        
        ts.add("Apple");
        ts.add("Banana");
        ts.add("Mango");
        ts.add("Orange");
        
        // a) Reverse the elements
        System.out.println("Original TreeSet: " + ts);
        System.out.println("Reversed: " + ts.descendingSet());
        
        // b) Iterate using Iterator
        System.out.println("\nIterating using Iterator:");
        Iterator<String> itr = ts.iterator();
        while(itr.hasNext()) {
            System.out.println(itr.next());
        }
        
        // c) Check if element exists
        String search = "Mango";
        if(ts.contains(search)) {
            System.out.println("\n" + search + " exists in TreeSet");
        } else {
            System.out.println("\n" + search + " does not exist");
        }
    }
}