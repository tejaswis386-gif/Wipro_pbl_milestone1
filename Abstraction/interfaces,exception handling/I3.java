// Q2: Create interface Test with abstract method
interface Test {
    int myFunction(int a, int b, int c); // takes 3 integer parameters
}

public class I3 {
    public static void main(String[] args) {
        
        // t1 should add three integer parameters using lambda
        Test t1 = (a, b, c) -> a + b + c;
        
        // t2 should multiply three integer parameters using lambda
        Test t2 = (a, b, c) -> a * b * c;
        
        // Call myFunction using t1 and t2 and print result
        int sum = t1.myFunction(2, 3, 4);
        int product = t2.myFunction(2, 3, 4);
        
        System.out.println("Addition Result: " + sum);
        System.out.println("Multiplication Result: " + product);
    }
}