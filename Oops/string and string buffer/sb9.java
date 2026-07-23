public class sb9 {
    public static void main(String[] args) {
        String a = "Hello", b = "World";
        StringBuilder sb = new StringBuilder();
        int i=0;
        while(i < a.length() || i < b.length()) {
            if(i < a.length()) sb.append(a.charAt(i));
            if(i < b.length()) sb.append(b.charAt(i));
            i++;
        }
        System.out.println(sb);
    }
}