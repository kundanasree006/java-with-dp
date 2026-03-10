public class Tribonacci{
    static int tribR(int n){
        if(n==0)
        return 0;
        if(n==1 || n==2)
        return 1;
        return tribR(n-1)+tribR(n-2)+tribR(n-3);
    }
    public static void main(String args[]){
        int a=tribR(5);
        System.out.println(a);
    }
}