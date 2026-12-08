class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        int[][] dp=new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return ways(m-1,n-1,obstacleGrid,dp);
    }
    public static int ways(int i,int j,int[][] oG,int[][] dp){
        if(i==0 && j==0) {
            if(oG[0][0]==1) return 0;
            dp[0][0]=1;
            return 1;
        }
        if(i<0 || j<0) return 0;
        if(oG[i][j]==1){
            dp[i][j]=0;
            return 0;
        }
        if(dp[i][j]!=-1) return dp[i][j];
        int left=ways(i,j-1,oG,dp);
        int right=ways(i-1,j,oG,dp);
        return dp[i][j]=left+right;
    }
}