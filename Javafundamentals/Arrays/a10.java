public class a10 {
    public static void main(String[] args){
        int[] arr = {1, 0, 1, 0, 0, 1, 1};
        for(int i : arr) if(i % 2 == 0) System.out.print(i + " ");
        for(int i : arr) if(i % 2!= 0) System.out.print(i + " ");
    }
}