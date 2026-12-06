class Solution {
    public int rob(int[] nums) {
        int l=nums.length;
        if(l==1) return nums[0];
        int[] m=new int[l];
        Arrays.fill(m,-1);
        int temp=nums[l-1];
        nums[l-1]=0;
        int r1=s(nums,m,0,l-1);
        nums[0]=0;
        nums[l-1]=temp;
        int[] n=new int[l];
        Arrays.fill(n,-1);
        int r2=s(nums,n,0,l-1);
        return Math.max(r1,r2);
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