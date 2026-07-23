public class fcs_17 {
    public static void main(String[] args){
        String str = args[0];
        int num = Integer.parseInt(str);
        int original = num;
        int rev = 0;
        
        while(num!= 0){
            rev = rev * 10 + num % 10;
            num = num / 10;
        }
        if(original == rev)
            System.out.println(str + " is a palindrome");
        else
            System.out.println(str + " is not a palindrome");
    }
}