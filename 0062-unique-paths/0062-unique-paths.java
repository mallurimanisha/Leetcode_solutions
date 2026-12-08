class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m][n];
        return ways(m-1,n-1,dp);
    }
    public static int ways(int i,int j,int[][] dp){
        if(i==0 && j==0) {
            dp[0][0]=1;
            return 1;
        }
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=0) return dp[i][j];
        int left=ways(i,j-1,dp);
        int right=ways(i-1,j,dp);
        return dp[i][j]=left+right;
    }
}