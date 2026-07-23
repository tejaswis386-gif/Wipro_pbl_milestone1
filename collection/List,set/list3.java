import java.util.ArrayList;
import java.util.Iterator;

public class list3 {
    static void printAll(ArrayList<String> list) {
        Iterator<String> itr = list.iterator();
        while(itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
    
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Apple");
        names.add("Banana");
        names.add("Mango");
        
        printAll(names);
    }
}