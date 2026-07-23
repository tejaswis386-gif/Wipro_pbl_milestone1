public class sb4 {
    public static void main(String[] args) {
        String str = "TomCat";
        System.out.println(str.length() % 2 == 0? str.substring(0, str.length()/2) : "null");
    }
}