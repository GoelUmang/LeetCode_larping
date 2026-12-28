class Solution {
    public int minProductSum(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int n = nums1.length;
        int j = n-1;
        int product = 0;

        for(int i = 0; i < n ;i++){
            product += nums1[i] * nums2[j--];
        }
        return product;
    }
}