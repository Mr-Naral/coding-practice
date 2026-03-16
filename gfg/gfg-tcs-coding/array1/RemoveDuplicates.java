import java.util.Arrays;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {1,23,4,11,1,9,4,11};
        int[] newArr = new int[arr.length];
        // for ( int i = 0 ; i< arr.length ; i++){

        // }
        Arrays.sort(arr);
        int j = 0 ;
        for(int i = 0 ; i <arr.length ; i++){
            if(i>=1 && newArr[j-1]==arr[i]) {
                continue;
            }else{
                newArr[j]= arr[i];
                j++;
            }
        }
        for(int i = 0 ; i <j ; i++){
            System.out.print(newArr[i]+" ");
        }
    }
}
