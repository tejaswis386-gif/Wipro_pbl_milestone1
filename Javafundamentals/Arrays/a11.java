public class a11 {
    public static void main(String[] args){
        int[] arr = {1, 4, 1, 4};
        boolean flag = true;
        for(int i : arr){
            if(i!= 1 && i!= 4) flag = false;
        }
        System.out.println(flag);
    }
}