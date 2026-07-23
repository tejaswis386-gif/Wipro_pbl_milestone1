import java.util.Arrays;
public class a5 {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5, 6};
        Arrays.sort(arr);
        System.out.println("Largest 2: " + arr[arr.length-1] + ", " + arr[arr.length-2]);
        System.out.println("Smallest 2: " + arr[0] + ", " + arr[1]);
    }
}