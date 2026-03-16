public class SecLargest {
    public static void main(String[] args) {
        int[] arr = {7,7,7,7,3,7};
        int largest = 0 ;
        int secLargest = -1;
        if(arr.length<2){
            System.out.println("no sec largest present");
            return ;
        }
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i]>largest ){
                largest = arr[i];
            }
            if(arr[i]<largest && arr[i]>secLargest){
                secLargest = arr[i];
            }
        }
        System.out.println(secLargest);
    }
}
