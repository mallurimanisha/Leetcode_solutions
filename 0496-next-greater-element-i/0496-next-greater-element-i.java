class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int l=nums2.length;
        for(int i=0;i<nums1.length;i++){
            int j=0;
            for( j=0;j<l;j++){
                if(nums1[i]==nums2[j]){
                    while(j<l-1){
                        j++;
                        if(nums2[j]>nums1[i]){
                            nums1[i]=nums2[j];
                            j=-1;
                            break;
                        }
                    }
                    if (j!=-1) {
                        nums1[i] = -1;
                    }
                    break;
                }
            }
        }
        return nums1;
    }
}