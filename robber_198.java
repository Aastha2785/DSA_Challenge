public class robber_198 {
    static int robbery(int n[]){
        int dp[]=new int[n.length];
        dp[0]=n[0];
        dp[1]=Math.max(n[0],n[1]);
        for(int i=2;i<n.length;i++){
            dp[i]=Math.max(n[i]+dp[i-2],dp[i-1]);

        }
        return dp[n.length-1];
    }
    public static void main(String args[]){
        int n[]={2,7,9,6,1};
        System.out.println(robbery(n));
    }
}
