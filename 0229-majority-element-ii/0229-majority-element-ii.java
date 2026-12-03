class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> a=new ArrayList<>();
        Arrays.sort(nums);
        int l=nums.length;
        int c=1;
        for(int i=1;i<l;i++){
            if(nums[i]==nums[i-1]) c++;
            else {
                if(c>l/3) a.add(nums[i-1]);
                c=1;
            }
        }
        if(c>l/3) a.add(nums[l-1]);
        return a;
    }
}