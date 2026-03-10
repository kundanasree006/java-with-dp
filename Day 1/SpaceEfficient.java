public class SpaceEfficient{
    static int fib(int n){
        if(n==0)
        return 0;
        if(n==1)
        return 1;
        int prev2=0;
        int prev1=1;
        for(int i=2;i<=2;i++){
            int curr=prev2+prev1;
            prev2=prev1;
            prev1=curr;
        }
        return prev1;
    }
    public static void main(String[] args){
        int ans=fib(7);
        System.out.println(ans);
    }
}