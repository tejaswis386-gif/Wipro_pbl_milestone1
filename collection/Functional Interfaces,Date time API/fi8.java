import java.util.*;
import java.util.function.Supplier;

public class fi8 {
    
    static boolean isPrime(int n) {
        if(n <= 1) return false;
        for(int i = 2; i <= n/2; i++) {
            if(n % i == 0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) {
        // Supplier to generate first 10 primes
        Supplier<ArrayList<Integer>> supplier = () -> {
            ArrayList<Integer> primes = new ArrayList<>();
            int num = 2;
            while(primes.size() < 10) {
                if(isPrime(num)) primes.add(num);
                num++;
            }
            return primes;
        };
        
        ArrayList<Integer> result = supplier.get();
        System.out.println("First 10 Prime Numbers: " + result);
    }
}