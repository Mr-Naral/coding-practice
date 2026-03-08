public class SumOfSquares {
    public static void main(String[] args) {
        int n = 2;
        int sum = 0 ;

        //M1
        for (int i = 1; i <= n; i++) {
            sum+=i*i;
        }
        System.out.println(sum);

        //m2
        System.out.println((n*(n+1))/2*(2*n+1)/3);
    }
}
