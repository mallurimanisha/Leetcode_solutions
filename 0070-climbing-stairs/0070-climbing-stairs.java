class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        dp[0]=0;
        dp[1]=1;
        if(n>1) dp[2]=2;
        return res(dp,n);
    }
    public static int res(int[] dp,int n){
        if(dp[n]==0) dp[n]=res(dp,n-2)+res(dp,n-1);
        return dp[n];
    }
}