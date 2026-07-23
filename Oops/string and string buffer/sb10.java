public class sb10 {
    public static void main(String[] args) {
        String str = "Wipro";
        int n = 3;
        String sub = str.substring(str.length()-n);
        System.out.println(sub.repeat(n));
    }
}