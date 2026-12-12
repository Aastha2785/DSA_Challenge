import java.util.*;
class climb_700{
    static int climb(int n,int dp[]){
        if(n<=2)
            return n;
        if(dp[n]==-1){
            dp[n]=climb(n-1,dp)+climb(n-2,dp);
        }
        return dp[n];
    }
    public static void main(String args[]){
        int n=5;
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        int x=climb(n,dp);
        System.out.println(x);
    }
}