class Solution {
    public int maxProduct(int[] nums) {
        int low = nums[0];
        int high = nums[0];
        int ans = nums[0];

        for(int i = 1; i < nums.length ; i++ ){
            int curr = nums[i];
            int old = high;

            //the best would be curr or prev * curr
            high = Math.max(curr, Math.max(old * curr , curr * low));
            low = Math.min(curr, Math.min(old * curr, low * curr ));

            ans = Math.max(ans, high);
        }
        return ans;
    }
}