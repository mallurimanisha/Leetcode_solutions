class Solution {
    public int[] sortArrayByParityII(int[] nums) {
         ArrayList<Integer> e=new ArrayList<>();
        ArrayList<Integer> o=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0) e.add(nums[i]);
            else o.add(nums[i]);
        }
        int el=0;
        int ol=0;
        int i=0;
        while(el+ol<nums.length){
            nums[i]=e.get(el);
            el++;
            i++;
            nums[i]=o.get(ol);
            ol++;
            i++;
        }
        return nums;
    }
}