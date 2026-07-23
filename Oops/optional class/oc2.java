import java.util.Optional;

public class oc2 {
    public static void main(String[] args) {
        String address = null; // test kosam null petta
        // String address = "Hyderabad"; // value unte adhi print avthundi

        Optional<String> opt = Optional.ofNullable(address);
        
        // null aithe "India" print chestundi
        System.out.println(opt.orElse("India"));
    }
}