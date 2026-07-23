// Functional Interface
interface FactorialInterface {
    int factorial(int n);
}

class FactorialClass {
    // Instance method
    int factorial(int n) {
        int fact = 1;
        for(int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}

public class mr1 {
    public static void main(String[] args) {
        FactorialClass obj = new FactorialClass();
        
        // Instance Method Reference
        FactorialInterface fi = obj::factorial;
        
        int result = fi.factorial(5);
        System.out.println("Factorial of 5 = " + result);
    }
}