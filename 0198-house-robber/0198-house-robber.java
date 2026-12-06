class Solution {
    public int rob(int[] nums) {
        int l=nums.length;
        int[] m=new int[l];
        Arrays.fill(m,-1);
        return s(nums,m,0,l-1);
    }
    public static int s(int[] nums,int[] m,int sum,int n){
        if(n==0) return nums[0];
        if(n<0) return 0;
        if(m[n]!=-1) return m[n];
        int pick=nums[n]+s(nums,m,sum,n-2);
        int npick=s(nums,m,sum,n-1);
        m[n]=Math.max(pick,npick);
        return m[n];
    }
}