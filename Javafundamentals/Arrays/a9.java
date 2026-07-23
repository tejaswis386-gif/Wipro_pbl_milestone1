public class a9 {
    public static void main(String[] args){
        int[] arr = {1, 10, 10, 2};
        int[] res = new int[arr.length];
        int k = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i]!= 10) res[k++] = arr[i];
        }
        for(int i = 0; i < res.length; i++) System.out.print(res[i] + " ");
    }
}