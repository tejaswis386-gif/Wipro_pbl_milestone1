public class sb6 {
    public static void main(String[] args) {
        String a = "hi", b = "hello";
        String shortStr = a.length() < b.length()? a : b;
        String longStr = a.length() >= b.length()? a : b;
        System.out.println(shortStr + longStr + shortStr);
    }
}