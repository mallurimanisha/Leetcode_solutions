class Solution {
    public boolean canPartition(int[] nums) {
        int l=nums.length;
        int s=0;
        for(int i=0;i<l;i++){
            s+=nums[i];
        }
        int[][] dp=new int[l][s+1];
        return fun(l-1,s,nums,dp,s);
    }
    public static boolean fun(int n,int s1,int[] nums,int[][] dp,int s){
        if(s1*2==s) return true;
        if(n<0 || s1*2<s) return false;
        if(dp[n][s1]!=0){
            if(dp[n][s1]==1) return true;
            return false;
        }
        boolean t=fun(n-1,s1-nums[n],nums,dp,s);
        boolean nt=fun(n-1,s1,nums,dp,s);
        if(t||nt) dp[n][s1]=1;
        else dp[n][s1]=-1;
        return t||nt;
    }
}