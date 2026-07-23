import java.util.Optional;

public class oc1 {
    public static void main(String[] args) {
        String names[] = new String[5]; // names[0] = null
        
        Optional<String> opt = Optional.ofNullable(names[0]);
        
        // isPresent tho check chesi length print cheyadam
        if(opt.isPresent()) {
            System.out.println(opt.get().length());
        } else {
            System.out.println(0); // null aithe 0 print
        }
        
        // Short ga ila kuda rayochu
        // System.out.println(opt.map(String::length).orElse(0));
    }
}