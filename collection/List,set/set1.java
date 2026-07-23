import java.util.HashSet;

class CountrySet {
    HashSet<String> H1 = new HashSet<>();
    
    // Method to add country and return HashSet
    public HashSet<String> saveCountryNames(String CountryName) {
        H1.add(CountryName);
        return H1;
    }
    
    // Method to get country if exists else null
    public String getCountry(String CountryName) {
        for(String s : H1) {
            if(s.equals(CountryName)) {
                return s;
            }
        }
        return null;
    }
}

public class set1 {
    public static void main(String[] args) {
        CountrySet cs = new CountrySet();
        
        cs.saveCountryNames("India");
        cs.saveCountryNames("USA");
        cs.saveCountryNames("Japan");
        
        System.out.println("All Countries: " + cs.H1);
        System.out.println("Get India: " + cs.getCountry("India"));
        System.out.println("Get China: " + cs.getCountry("China"));
    }
}