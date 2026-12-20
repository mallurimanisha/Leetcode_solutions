class Solution {
    public int[] findDegrees(int[][] matrix) {
        int l=matrix.length;
        int m=matrix[0].length;
        int[] ans=new int[m];
        for(int i=0;i<m;i++){
            int c=0;
            for(int j=0;j<l;j++){
                c+=matrix[j][i];
            }
            ans[i]=c;
        }
        return ans;
    }
}