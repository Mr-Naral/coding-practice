

public class CheckIfArrayIsSorted {
    public static void main(String[] args) {
        int[] arr = {1,2,6,3,4,5};
        boolean isSorted = true ;
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]<arr[i-1]){
                isSorted= false ;
            }
        }
        System.out.println(isSorted);
    }
}
