class Calculator {
    
    // 1. static method for int power
    static int powerInt(int num1, int num2) {
        return (int) Math.pow(num1, num2);
    }

    // 2. static method for double power
    static double powerDouble(double num1, int num2) {
        return Math.pow(num1, num2);
    }
}

public class co2 {
    public static void main(String[] args) {
        // 3. invoking methods
        int result1 = Calculator.powerInt(2, 3);
        double result2 = Calculator.powerDouble(2.5, 3);
        
        System.out.println("2^3 = " + result1);
        System.out.println("2.5^3 = " + result2);
    }
}