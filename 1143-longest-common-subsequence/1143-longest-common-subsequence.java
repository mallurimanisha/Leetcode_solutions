class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        char[] sa1=text1.toCharArray();
        char[] sa2=text2.toCharArray();
        int[][] dp=new int[sa1.length][sa2.length];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return fun(sa1.length-1,sa2.length-1,sa1,sa2,dp);
    }
    public static int fun(int i,int j,char[] s1,char[] s2,int[][] dp){
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(s1[i]==s2[j]) return 1+fun(i-1,j-1,s1,s2,dp);
        else return dp[i][j]=0+Math.max(fun(i-1,j,s1,s2,dp),fun(i,j-1,s1,s2,dp));
    }
}