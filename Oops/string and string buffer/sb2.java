public class sb2 {
    public static void main(String[] args) {
        String a = "Mark", b = "kate";
        a = a.toLowerCase(); b = b.toLowerCase();
        if(a.charAt(a.length()-1) == b.charAt(0))
            System.out.println(a + b.substring(1));
        else
            System.out.println(a + b);
    }
}