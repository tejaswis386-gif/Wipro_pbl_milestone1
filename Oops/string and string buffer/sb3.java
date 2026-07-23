public class sb3 {
    public static void main(String[] args) {
        String str = "Wipro";
        int n = str.length();
        String sub = str.substring(0, 2);
        System.out.println(sub.repeat(n));
    }
}