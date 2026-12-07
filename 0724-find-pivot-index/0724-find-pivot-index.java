class Solution {
    public int pivotIndex(int[] nums) {
        int s=0;
        for(int i=0;i<nums.length;i++){
            s+=nums[i];
        }
        int ls=0;
        int rs=0;
        for(int i=0;i<nums.length;i++){
            rs=s-ls-nums[i];
            if(ls==rs) return i;
            ls+=nums[i];
        }
        return -1;
    }
}