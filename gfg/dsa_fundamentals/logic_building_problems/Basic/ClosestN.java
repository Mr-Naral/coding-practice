public class ClosestN {
    public static void main(String[] args) {
        int n = 13;
        int m = 5;

        //m1
        int absM = Math.abs(m);
        int closest = 0; 
        int minDiff=Integer.MAX_VALUE;

        for (int i = n-absM; i <= n+absM; i++) {
            if(i%m==0){
                int diff = Math.abs(n-i);
                if(diff < minDiff || diff==minDiff && Math.abs(i) < Math.abs(closest)) {
                    closest = i;
                    minDiff = diff;
                }
            }
        }
        System.out.println(closest);


        //m2 
        int q = n/m;
        int n1 = m*q;
        int n2 = n*m>0? m*(q+1):m*(q-1);
        if(Math.abs(n-n1)>Math.abs(n-n2)){
            System.out.println(n2);
        }else{
            System.out.println(n1);
        }
    }
}
