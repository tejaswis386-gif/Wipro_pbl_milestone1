public class a7 {
    public static void main(String[] args){
        int[] arr = {12, 34, 12, 45, 67, 89};
        System.out.print("O/P:{");
        for(int i = 0; i < arr.length; i++){
            boolean dup = false;
            for(int j = 0; j < i; j++){
                if(arr[i] == arr[j]) dup = true;
            }
            if(!dup) System.out.print(arr[i] + ",");
        }
        System.out.println("}");
    }
}