class Solution {
    public int firstMatchingIndex(String s) {
        int l=s.length();
        for(int i=0;i<l;i++){
            if(l-i-1<0) break;
            if(s.charAt(i)==s.charAt(l-i-1)) return i;
        }
        return -1;
    }
}