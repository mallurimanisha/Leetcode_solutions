class Solution {
    public long maxProduct(int[] nums) {
        int max=Integer.MIN_VALUE;
        long max2=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(nums[i]);
           if(nums[i]>max){
            max2=max;
            max=nums[i];
           }
           else if(nums[i]>max2){
            max2=nums[i];
           }
        }
        return max*max2*100000L;
    }
}