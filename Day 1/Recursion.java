public class Recursion{
    static int factR(int n){
        if(n==1)
        return 1;
        return n*factR(n-1);
    }
    public static void main(String args[] ){
        int a=factR(5);
        System.out.println(a);
    }
}