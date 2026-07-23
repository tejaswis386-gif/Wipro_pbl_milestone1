import java.util.*;
import java.util.StringJoiner;

public class sj1 {
    public static void main(String[] args) {
        // ArrayList with n names
        ArrayList<String> names = new ArrayList<>();
        names.add("Ravi");
        names.add("Kiran");
        names.add("Sita");
        names.add("Arjun");

        // StringJoiner with delimiter, prefix, suffix
        StringJoiner sj = new StringJoiner(", ", "{", "}");

        // forEach use chesi add cheyadam
        for(String name : names) {
            sj.add(name);
        }

        System.out.println(sj);
    }
}