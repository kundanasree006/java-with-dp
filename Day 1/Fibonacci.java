public class Fibonacci{
    static int fibR(int n){
        if(n==0)
        return 0;
        if(n==1)
        return 1;
        return fibR(n-1)+fibR(n-2);
    }
    public static void main(String args[]){
        int a=fibR(5);
        System.out.println(a);
    }
}