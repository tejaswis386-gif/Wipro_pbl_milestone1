import java.util.Scanner;

public class w3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        String bin = Integer.toBinaryString(num);
        System.out.println(String.format("%8s", bin).replace(' ', '0'));
    }
}