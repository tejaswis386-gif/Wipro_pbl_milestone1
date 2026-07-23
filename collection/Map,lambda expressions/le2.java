import java.util.*;

public class le2 {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();
        
        al.add("Apple");
        al.add("Banana");
        al.add("Mango");
        al.add("Orange");
        al.add("Grapes");
        al.add("Pineapple");
        al.add("Kiwi");
        al.add("Papaya");
        al.add("Guava");
        al.add("Watermelon");
        
        System.out.println("Original List: " + al);
        System.out.println("Reverse Order:");
        
        // Lambda with reverse iteration
        for(int i = al.size() - 1; i >= 0; i--) {
            final int index = i;
            al.forEach(s -> {
                if(al.indexOf(s) == index) 
                    System.out.print(s + " ");
            });
        }
        
        // Better way using forEach with reversed list
        System.out.println("\n\nBetter way:");
        Collections.reverse(al);
        al.forEach(s -> System.out.print(s + " "));
    }
}