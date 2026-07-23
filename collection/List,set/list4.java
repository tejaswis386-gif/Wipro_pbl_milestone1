import java.util.ArrayList;

public class list4 {
    public static void main(String[] args) {
        // Can store only numbers using Generics
        ArrayList<Number> numbers = new ArrayList<>();
        
        numbers.add(10);        // int
        numbers.add(20.5f);     // float
        numbers.add(30.75);     // double
        numbers.add(40L);       // long
        
        System.out.println(numbers);
    }
}