public class MultiplicationTable {
    //Method 1 
    public static void printTableWithM1(int n){
        for(int i=1;i<10;i++){
            System.out.println(n+" * "+i+" = "+n*i);
        }
    }

    //Method 2
    public static void printTableWithM2(int n, int i) {
        if (i == 10) {
            System.out.println(n + " * " + i + " = " + n * i);
            return;
        }
        System.out.println(n + " * " + i + "  = " + n * i);
        printTableWithM2(n, i + 1);
    }

    public static void main(String[] args) {
        int num = 9;
        printTableWithM1(num);
        System.out.println("----------");
        printTableWithM2(num,1);
    }
}
