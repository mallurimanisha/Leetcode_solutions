class Solution {
    public int kthFactor(int n, int k) {
        int c=0;
        int temp=1;
        while(n>=temp){
            if(n%temp==0){
                c++;
                if(c==k) return temp;
            }
            temp++;
        }
        return -1;
    }
}