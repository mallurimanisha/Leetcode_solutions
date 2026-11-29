class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        
       Set<Integer> s=new HashSet<>();
       for(int e:nums){
        s.add(e);
       }
        ArrayList<Integer> n=new ArrayList<>();
        
        
        for(int i=1;i<=nums.length;i++){
            if(!s.contains(i)) n.add(i);
        }
        return n;
    }
}