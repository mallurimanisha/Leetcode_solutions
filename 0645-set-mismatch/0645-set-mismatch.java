class Solution {
    public int[] findErrorNums(int[] nums) {
        Arrays.sort(nums);
        int[] res=new int[2];
        int c=0;
        for(int i=0;i<nums.length;i++){
           if(i>0 && nums[i]==nums[i-1]) res[0]=nums[i];
        }
        ArrayList<Integer> n=new ArrayList<>();
        n.add(nums[0]);
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[i-1]) {
                n.add(nums[i]);
            }
        }
        for(int i=0;i<n.size();i++){
            if(n.get(i)!=i+1) {
                res[1]=i+1;
                break;
            }
        }
        if(res[1]==0) res[1]=n.get(n.size()-1)+1;
        return res;
    }
}