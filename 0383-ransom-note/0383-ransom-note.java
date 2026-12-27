class Solution {
    public boolean canConstruct(String r, String m) {
        int l1=r.length();
        int l2=m.length();
        char[] a=r.toCharArray();
        char[] b=m.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        int j=0;
        for(int i=0;i<l2;i++){
            if(j==l1) return true;
            if(a[j]==b[i]){
                j++;
            }
        }
        return j==l1;
    }
}