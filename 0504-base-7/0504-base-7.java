class Solution {
    public String convertToBase7(int num) {
        int place=1;
        int res=0;
        while(num!=0){
            int r=num%7;
            res+=r*place;
            place*=10;
            num/=7;
        }
        return String.valueOf(res);
    }
}