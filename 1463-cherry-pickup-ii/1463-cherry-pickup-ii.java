class Solution {
    public int cherryPickup(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int res=Integer.MIN_VALUE;
        int[][][] dp=new int[m][n][n];
        for(int[][] mat: dp){
            for(int[] row:mat){
                Arrays.fill(row,-1);
            }
        }
       
            res=Math.max(res,maxi(0,0,n-1,grid,dp));
        
        return res;
    }
    public static int maxi(int i,int j1,int j2,int[][] grid,int[][][] dp){
        if(j1<0 || j2<0 || j1>=grid[0].length || j2>=grid[0].length) return (int) -1e9;
         if(i==grid.length-1) {
            if(j1==j2) return grid[i][j1];
            else return dp[i][j1][j2]=grid[i][j1]+grid[i][j2];
        }
        if(dp[i][j1][j2]!=-1) return dp[i][j1][j2];
        int max=Integer.MIN_VALUE;
        for(int l=-1;l<=1;l++){
            for(int r=-1;r<=1;r++){
                int val=0;
                if(j1==j2) val=grid[i][j1];
                else val=grid[i][j1]+grid[i][j2];
                val+=maxi(i+1,j1+l,j2+r,grid,dp);
                max=Math.max(val,max);
            }
        }
        return dp[i][j1][j2]=max;
    }

}