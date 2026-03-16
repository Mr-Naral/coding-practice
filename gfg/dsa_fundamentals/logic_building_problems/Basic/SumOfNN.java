public class SumOfNN {
    public static int findSum(int num){
        if(num==1){
            return 1;
        }
        return num + findSum(num-1);
    }
    public static void main(String[] args) {
        int n = 10;

        //Method 1 
        int sum = 0 ;
        for (int i = 1; i <= n; i++) {
            sum+=i;
        }
        System.out.println(sum);

        //Method 2 
        System.out.println((n/2)*(n+1));

        //Recursion Method 3 
        System.out.println(findSum(n));
    }
}
