class Solution {
    public String reversePrefix(String word, char ch) {
        int l=word.length();
        int p=word.indexOf(ch);
        String n="";
        for(int i=p;i>=0;i--){
            n+=word.charAt(i);
        }
        for(int i=p+1;i<l;i++){
             n+=word.charAt(i);
        }
        return n;
    }
}