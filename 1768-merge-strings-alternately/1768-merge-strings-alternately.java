class Solution {
    public String mergeAlternately(String w1, String w2) {
        int l1=w1.length();
        int l2=w2.length();
        StringBuilder sb = new StringBuilder(l1 + l2);
        int i=0;
        int j=0;
        while(i<l1 || j<l2){
            if(i<l1){
               sb.append(w1.charAt(i));
               i++;
            }
            if(j<l2){
               sb.append(w2.charAt(j));
                j++;
            }
        }
        return sb.toString();
    }
}