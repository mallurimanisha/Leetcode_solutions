class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int c=0;
        for(String w:words){
            if(!s.startsWith(w,c)) return false;
            c+=w.length();
            if(c==s.length()) return true;
        }
        return c==s.length();
    }
}