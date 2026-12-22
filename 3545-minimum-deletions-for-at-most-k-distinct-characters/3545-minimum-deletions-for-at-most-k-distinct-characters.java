class Solution {
    public int minDeletion(String s, int k) {
        int c=1;
        char[] ch=s.toCharArray() ;
        Arrays.sort(ch);      
        ArrayList<Integer> a=new ArrayList<>();
        for(int i=1;i<ch.length;i++){
            if(ch[i]==ch[i-1]) c++;
            else {
                a.add(c);
                c=1;
            }
        }
        a.add(c);
        Collections.sort(a);
        if(a.size()<=k) return 0;
        int ans=0;
        for(int i=0;i<a.size()-k;i++){
            ans+=a.get(i);
        }
        return ans;
    }
}