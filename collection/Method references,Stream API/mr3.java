// Functional Interface
interface PrimeInterface {
    PrimeCheck create(int n);
}

class PrimeCheck {
    // Parameterized Constructor
    PrimeCheck(int n) {
        boolean isPrime = true;
        if(n <= 1) isPrime = false;
        for(int i = 2; i <= n/2; i++) {
            if(n % i == 0) {
                isPrime = false;
                break;
            }
        }
        
        if(isPrime) 
            System.out.println(n + " is Prime");
        else 
            System.out.println(n + " is Not Prime");
    }
}

public class mr3 {
    public static void main(String[] args) {
        // Constructor Method Reference
        PrimeInterface pi = PrimeCheck::new;
        
        pi.create(7);   // Prime
        pi.create(10);  // Not Prime
    }
}