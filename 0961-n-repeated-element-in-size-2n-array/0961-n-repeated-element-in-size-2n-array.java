class Solution {
    public int repeatedNTimes(int[] nums) {
        int l=nums.length;
        Arrays.sort(nums);
        for(int i=0;i<=l/2;i++){
            if(nums[i]==nums[l/2+i-1]) return nums[i];
        }
        return nums[l-1];
    }
}