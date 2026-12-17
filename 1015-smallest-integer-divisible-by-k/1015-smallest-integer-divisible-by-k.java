class Solution {
    public int smallestRepunitDivByK(int k) {
        int n=1;
        int c=1;
        if(k%2==0) return -1;
        for(int i=0;i<k;i++){
            if(n%k==0) return c;
            n=(n*10+1)%k;
            c++;
        }
        return -1;
    }
}