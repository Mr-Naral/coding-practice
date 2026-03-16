



public class ReverseAnArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};
        int n = arr.length;
        for(int i = 0 ; i < n ; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int i = 0 ,j=n-1; i <= n/2; i++,j--){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp ;
        }
        for(int i = 0 ; i < n ; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
