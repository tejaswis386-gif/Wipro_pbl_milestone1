import java.util.*;

public class le1 {
    // Helper method to check prime
    static boolean isPrime(int n) {
        if(n <= 1) return false;
        for(int i = 2; i <= n/2; i++) {
            if(n % i == 0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        Random rand = new Random();
        
        // Add 25 random numbers
        for(int i = 0; i < 25; i++) {
            al.add(rand.nextInt(100) + 1);
        }
        
        System.out.println("ArrayList: " + al);
        System.out.println("Prime Numbers:");
        
        // Lambda to print primes
        al.forEach(n -> {
            if(isPrime(n)) {
                System.out.print(n + " ");
            }
        });
    }
}