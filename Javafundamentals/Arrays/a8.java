public class a8 {
    public static void main(String[] args){
        int[] arr = {10, 3, 6, 1, 2, 7, 9};
        int sum = 0;
        boolean flag = false;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 6) flag = true;
            else if(arr[i] == 7 && flag) flag = false;
            else if(!flag) sum += arr[i];
        }
        System.out.println(sum);
    }
}