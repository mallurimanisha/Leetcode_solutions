class Solution {
    public int[] rearrangeArray(int[] nums) {
        ArrayList<Integer> p=new ArrayList<>();
        ArrayList<Integer> n=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0) n.add(nums[i]);
            else p.add(nums[i]);
        }
        int i=0;
        int pl=0;
        int nl=0;
        while(i<nums.length){
            nums[i]=p.get(pl);
            pl++;
            i++;
            nums[i]=n.get(nl);
            nl++;
            i++;
        }
        return nums;
    }
}