class Solution {
    public int maxProduct(int[] arr) {
        // code here
    int max = 1;
    int min = 1;
    int ans=arr[0];
    for (int i = 0; i < arr.length; i++) {
        int temp = max;
         int pmax = Math.max(max, min);
         int pmin = Math.min(temp, min);
        if(arr[i]==0){
            min=1;
            max=1;
        }
      min = Math.min(arr[i],Math.min(pmax*arr[i],pmin * arr[i]));
      max = Math.max(arr[i],Math.max(pmin*arr[i],pmax * arr[i]));
      if(max>ans) ans=max;
    }
    return ans;
    }
}