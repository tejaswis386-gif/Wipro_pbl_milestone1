import java.util.StringJoiner;

public class sj2 {
    public static void main(String[] args) {
        // s1 with cities
        StringJoiner s1 = new StringJoiner("-");
        s1.add("Hyderabad").add("Chennai").add("Bangalore");

        // s2 with cities
        StringJoiner s2 = new StringJoiner("-");
        s2.add("Delhi").add("Mumbai").add("Pune");

        // i) s1 merged to s2
        StringJoiner temp1 = new StringJoiner("-");
        temp1.merge(s1).merge(s2);
        System.out.println("s1 merged to s2: " + temp1);

        // ii) s2 merged to s1
        StringJoiner temp2 = new StringJoiner("-");
        temp2.merge(s2).merge(s1);
        System.out.println("s2 merged to s1: " + temp2);
    }
}