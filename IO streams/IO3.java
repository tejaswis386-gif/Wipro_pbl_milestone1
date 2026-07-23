import java.io.*;
import java.util.*;

public class IO3 {
    public static void main(String[] args) throws IOException {
        if(args.length < 2) {
            System.out.println("Usage: java FileWordCount inputFile.txt outputFile.txt");
            return;
        }
        
        String inputFile = args[0];
        String outputFile = args[1];
        
        // TreeMap = automatic ga sort chestundi
        Map<String, Integer> map = new TreeMap<>();
        
        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        String line;
        while((line = br.readLine())!= null) {
            String[] words = line.split("\\s+"); // space tho split
            for(String word : words) {
                word = word.toLowerCase(); // case ignore
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }
        br.close();
        
        BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile));
        for(Map.Entry<String, Integer> entry : map.entrySet()) {
            bw.write(entry.getKey() + " : " + entry.getValue());
            bw.newLine();
        }
        bw.close();
    }
}