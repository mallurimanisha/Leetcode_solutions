class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m=matrix.length;
        int[][] dp=new int[m][m];
        int min=Integer.MAX_VALUE;
        for(int[] row:dp){
            Arrays.fill(row,Integer.MIN_VALUE);
        }
        for(int i=0;i<m;i++){
            min=Math.min(mini(0,i,matrix,dp,m),min);
        }
        return min;
    }
    public static int mini(int i,int j,int[][] matrix,int[][] dp,int m){
        if(j>=m || j<0) return (int) 1e9;
        if(i==m-1) return matrix[i][j];
        if(dp[i][j]!=Integer.MIN_VALUE) return dp[i][j];
        int d=matrix[i][j]+mini(i+1,j,matrix,dp,m);
        int dl=matrix[i][j]+mini(i+1,j-1,matrix,dp,m);
        int dr=matrix[i][j]+mini(i+1,j+1,matrix,dp,m);
        int h=Math.min(d,dl);
        return dp[i][j]=Math.min(h,dr);
    }
}