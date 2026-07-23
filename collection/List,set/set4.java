import java.util.TreeSet;

class CountryTreeSet {
    TreeSet<String> H1 = new TreeSet<>();
    
    // Method to add country and return TreeSet
    public TreeSet<String> saveCountryNames(String CountryName) {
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

public class set4 {
    public static void main(String[] args) {
        CountryTreeSet cs = new CountryTreeSet();
        
        cs.saveCountryNames("India");
        cs.saveCountryNames("USA");
        cs.saveCountryNames("Japan");
        
        System.out.println("All Countries: " + cs.H1); // Sorted order
        System.out.println("Get USA: " + cs.getCountry("USA"));
        System.out.println("Get UK: " + cs.getCountry("UK"));
    }
}