class Solution {
    public int findTargetSumWays(int[] arr, int diff) {
        int ts=0;
        for(int i=0;i<arr.length;i++){
            ts+=arr[i];
        }
        int[][] dp=new int[arr.length][ts+1];
        for(int[] row: dp) {
            Arrays.fill(row,-1);
        }
        return fun(0,0,diff,arr,dp,ts);
    }
    public static int fun(int i,int s,int d,int[] arr,int[][] dp,int ts){
        if(i==arr.length){
            if(s-(ts-s)==d) return 1;
            return 0;
        }
        if(dp[i][s]!=-1) return dp[i][s];
        int ta=fun(i+1,s+arr[i],d,arr,dp,ts);
        int nt=fun(i+1,s,d,arr,dp,ts);
        return dp[i][s]=ta+nt;
    }
}