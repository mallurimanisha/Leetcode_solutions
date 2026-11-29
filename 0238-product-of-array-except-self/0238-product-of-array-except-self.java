class Solution {
    public int[] productExceptSelf(int[] nums) {
        int l=nums.length;
        int[] res=new int[l];
        int p=1;
        int p2=1;
        for(int i=0;i<l;i++){
            res[i]=p;
            p*=nums[i];
        }
        for(int i=l-1;i>=0;i--){
            res[i]*=p2;
            p2*=nums[i];
        }
        return res;
    }
}