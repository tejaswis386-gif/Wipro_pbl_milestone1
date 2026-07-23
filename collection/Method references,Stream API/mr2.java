// Functional Interface
interface DigitCountInterface {
    int digitCount(int n);
}

class DigitClass {
    // Static method
    static int digitCount(int n) {
        int count = 0;
        while(n != 0) {
            n = n / 10;
            count++;
        }
        return count;
    }
}

public class mr2 {
    public static void main(String[] args) {
        // Static Method Reference
        DigitCountInterface di = DigitClass::digitCount;
        
        int result = di.digitCount(12345);
        System.out.println("Number of digits in 12345 = " + result);
    }
}