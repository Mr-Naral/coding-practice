public class SwapTwoN{
    
    public static void main(String[] args) {
        int a = 10;
        int b = 12;
        
        System.out.println("a - "+ a );
        System.out.println("b - "+ b );

        //m1
        int temp = a;
        a = b;
        b= temp;

        System.out.println("a - "+ a );
        System.out.println("b - "+ b );

        //m2
        a= (a+b-(b=a));
        System.out.println("a - "+ a );
        System.out.println("b - "+ b );

        //m3
        a= (a+b);
        b= a-b;
        a= a-b;
        System.out.println("a - "+ a );
        System.out.println("b - "+ b );
    }
}