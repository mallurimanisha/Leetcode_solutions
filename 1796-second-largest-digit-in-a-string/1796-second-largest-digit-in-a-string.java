class Solution {
    public int secondHighest(String s) {
        char[] ch=s.toCharArray();
        int m=-1;
        int sm=-1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(ch[i])){
                int n=ch[i]-'0';
                if( m<n) {
                    int temp=m;
                    m=n;
                    sm=temp;
                }
                else if(n!=m && sm<n){
                    sm=n;
                }
            }
        }
        return sm;
    }
}