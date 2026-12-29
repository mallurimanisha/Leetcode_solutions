class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        List<List<Integer>> n=new ArrayList<>();
        for( int num: nums){
            boolean p=false;
            for(List<Integer> r:n){
                if(!r.contains(num)) {
                    r.add(num);
                    p=true;
                    break;
                }
            }
            if(!p){
                List<Integer> nc=new ArrayList<>();
                nc.add(num);
                n.add(nc);
            }
        }
        return n;
    }
}