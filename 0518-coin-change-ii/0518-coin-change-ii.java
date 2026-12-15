class Solution {
    public int change(int amount, int[] coins) {
      int[][] dp=new int[coins.length][amount+1];
        for(int[] row: dp){
            Arrays.fill(row,-1);
        }
        return fun(0,0,coins,dp,amount);
    }
    public static int fun(int i,int cs,int[] coins,int[][] dp,int t){
        if(i==coins.length){
            if(cs==t) return 1;
            return 0;
        }
        if(cs==t) return 1;
        if(dp[i][cs]!=-1) return dp[i][cs];
        int tk=0;
        if(cs+coins[i]<=t) tk=fun(i,cs+coins[i],coins,dp,t);
        int nt=fun(i+1,cs,coins,dp,t);
        return dp[i][cs]=tk+nt;  
    }
}