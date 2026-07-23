import java.util.*;

public class map2 {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        
        map.put("A", "Apple");
        map.put("B", "Banana");
        map.put("C", "Mango");
        
        // a) Check if key exists
        System.out.println("Key 'B' exists: " + map.containsKey("B"));
        
        // b) Check if value exists
        System.out.println("Value 'Mango' exists: " + map.containsValue("Mango"));
        
        // c) Iterate using Iterator
        System.out.println("\nIterating using Iterator:");
        Iterator<Map.Entry<String, String>> itr = map.entrySet().iterator();
        while(itr.hasNext()) {
            Map.Entry<String, String> entry = itr.next();
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}