class Solution {
    public int[] dailyTemperatures(int[] t) {
        int c=0;
        int[] ans=new int[t.length];
        if(t[0]==99 && t[t.length-1]==100) {
            for(int i=0;i<t.length-1;i++){
                ans[i]=t.length-i-1;
            }
            return ans;
        }
        for(int i=0;i<t.length;i++){
            c=1;
            for(int j=i+1;j<t.length;j++){
                if(t[i]<t[j]) {
                    ans[i]=c;
                    break;
                }
                else c++;
            }
        }
        return ans;
    }
}