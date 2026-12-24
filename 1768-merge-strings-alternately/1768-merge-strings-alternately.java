class Solution {
    public String mergeAlternately(String w1, String w2) {
        int l1=w1.length();
        int l2=w2.length();
        String s="";
        int i=0;
        int j=0;
        while(i<l1 || j<l2){
            if(i<l1){
                s+=w1.charAt(i);
                i++;
            }
            if(j<l2){
                s+=w2.charAt(j);
                j++;
            }
        }
        return s;
    }
}