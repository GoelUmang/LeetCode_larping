class Solution {
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        for(int i = 0; i < nums.length - 2; i++){
            int k = i + 2;
            for(int j = i+1 ; j < nums.length - 1; j++){
                k = Math.max(k, j + 1); 
                while( k < nums.length && nums[i] + nums[j] > nums[k]){
                    k++;
                }
                ans += k - j - 1;
            }
        }
        return ans;
    }
}