import java.util.*;

class CountryCapital {
    HashMap<String, String> M1 = new HashMap<>();
    
    // 1. saveCountryCapital
    public HashMap<String, String> saveCountryCapital(String CountryName, String capital) {
        M1.put(CountryName, capital);
        return M1;
    }
    
    // 2. getCapital
    public String getCapital(String CountryName) {
        return M1.get(CountryName);
    }
    
    // 3. getCountry
    public String getCountry(String capitalName) {
        for(Map.Entry<String, String> entry : M1.entrySet()) {
            if(entry.getValue().equals(capitalName)) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    // 4. Reverse map: Capital as key, Country as value
    public HashMap<String, String> reverseMap() {
        HashMap<String, String> M2 = new HashMap<>();
        for(Map.Entry<String, String> entry : M1.entrySet()) {
            M2.put(entry.getValue(), entry.getKey());
        }
        return M2;
    }
    
    // 5. Get all countries as ArrayList
    public ArrayList<String> getCountryList() {
        return new ArrayList<>(M1.keySet());
    }
}

public class map1 {
    public static void main(String[] args) {
        CountryCapital cc = new CountryCapital();
        
        cc.saveCountryCapital("India", "Delhi");
        cc.saveCountryCapital("Japan", "Tokyo");
        cc.saveCountryCapital("USA", "Washington");
        
        System.out.println("Map M1: " + cc.M1);
        System.out.println("Capital of India: " + cc.getCapital("India"));
        System.out.println("Country of Tokyo: " + cc.getCountry("Tokyo"));
        System.out.println("Reversed Map M2: " + cc.reverseMap());
        System.out.println("Country List: " + cc.getCountryList());
    }
}