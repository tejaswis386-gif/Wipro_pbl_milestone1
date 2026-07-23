// Step 1: User Defined Exception
class InvalidCountryException extends Exception {
    InvalidCountryException(String msg){
        super(msg);
    }
}

class UserRegistration {
    // Step 2: registerUser method
    void registerUser(String username, String userCountry) throws InvalidCountryException {
        if(!userCountry.equals("India")){
            throw new InvalidCountryException("User Outside India cannot be registered");
        } else {
            System.out.println("User registration done successfully");
        }
    }
}

public class I7 {
    public static void main(String[] args) {
        UserRegistration ur = new UserRegistration();
        try {
            ur.registerUser("Mickey", "US"); // Example 1
        } catch(InvalidCountryException e) {
            System.out.println(e.getMessage());
        }
        try {
            ur.registerUser("Mini", "India"); // Example 2
        } catch(InvalidCountryException e) {
            System.out.println(e.getMessage());
        }
    }
}