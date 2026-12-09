class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int l = triangle.size();
        Integer[][] dp = new Integer[l][l];
        return mini(0,0,triangle,dp,l);

    }
    public static int mini(int i,int j,List<List<Integer>> t,Integer[][] dp,int n){
        if(i==n-1) return t.get(i).get(j);
        if(dp[i][j]!=null) return dp[i][j];
        int d=t.get(i).get(j)+mini(i+1,j,t,dp,n);
        int dg=t.get(i).get(j)+mini(i+1,j+1,t,dp,n);
        return dp[i][j]=Math.min(d,dg);
    }
}