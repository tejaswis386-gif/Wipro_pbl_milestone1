import java.util.*;

public class map4 {
    public static void main(String[] args) {
        HashMap<String, Integer> contactList = new HashMap<>();
        
        contactList.put("Ravi", 9876543210);
        contactList.put("Sita", 9123456780);
        contactList.put("Kiran", 9988776655);
        
        // a) Check key exists
        System.out.println("Key 'Ravi' exists: " + contactList.containsKey("Ravi"));
        
        // b) Check value exists
        System.out.println("Number 9123456780 exists: " + contactList.containsValue(9123456780));
        
        // c) Iterate using Iterator
        System.out.println("\nContact List:");
        Iterator<Map.Entry<String, Integer>> itr = contactList.entrySet().iterator();
        while(itr.hasNext()) {
            Map.Entry<String, Integer> entry = itr.next();
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}