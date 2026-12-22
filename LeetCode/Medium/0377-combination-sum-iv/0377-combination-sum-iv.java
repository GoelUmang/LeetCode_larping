class Solution {
    int[] memo;
    int[] nums;
    int target;
    public int combinationSum4(int[] nums, int target) {
        memo = new int[target + 1];
        Arrays.fill(memo, -1);

        this.nums = nums;
        this.target = target;
        return dp(0);
    }
    int dp(int sum){
        if(sum == target ) return 1;
        if(sum > target) return 0;

        if(memo[sum] != -1) return memo[sum];
        int ways = 0;
        for(int i = 0 ; i < nums.length ; i++){
            ways += dp(sum + nums[i]);
        }
        return memo[sum] = ways;
    }
}