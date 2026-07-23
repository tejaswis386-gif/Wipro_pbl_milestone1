import java.io.*;
import java.util.Scanner;

public class IO1 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the file name");
        String fileName = sc.nextLine();
        
        System.out.println("Enter the character to be counted");
        char ch = sc.nextLine().charAt(0);
        ch = Character.toLowerCase(ch); // case insensitive kosam
        
        int count = 0;
        FileReader fr = new FileReader(fileName);
        int i;
        while((i = fr.read())!= -1) {
            char c = Character.toLowerCase((char)i);
            if(c == ch) count++;
        }
        fr.close();
        
        System.out.println("File '" + fileName + "' has " + count + " instances of letter '" + ch + "'.");
        sc.close();
    }
}