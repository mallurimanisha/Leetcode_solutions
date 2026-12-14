class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount==0) return 0;
        int[][] dp=new int[coins.length][amount+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int ans=fun(0,0,coins,dp,amount);
        if(ans>=(int) 1e9) return -1;
        return ans;
    }
    public static int fun(int i,int sum,int[] coins,int[][] dp,int a){
        if(sum>a) return  -1;
        if(sum<a && i==coins.length) return (int) 1e9;
        if(sum==a) return 0;
        if(dp[i][sum]!=-1) return dp[i][sum];
        int tk=(int) 1e9;
        if(coins[i]<=a-sum) tk=1+fun(i,sum+coins[i],coins,dp,a);
        int nt=fun(i+1,sum,coins,dp,a);
        return dp[i][sum]=Math.min(tk,nt); 
    }
}