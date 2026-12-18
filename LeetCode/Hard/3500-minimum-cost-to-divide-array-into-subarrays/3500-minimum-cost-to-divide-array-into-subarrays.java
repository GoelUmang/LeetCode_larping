class Solution {
    long[] prefixSumNums;
    long[] prefixSumCosts;
    int n;
    int k;
    long[] memo;
    public long minimumCost(int[] nums, int[] cost, int k) {
        n = nums.length;
        this.k = k;

        memo = new long[n];
            Arrays.fill(memo, -1);

        prefixSumNums = new long[n+1];
        prefixSumCosts = new long[n+1];


        for(int i = 0; i < n ; i++){
            prefixSumNums[i+1] = prefixSumNums[i] + nums[i];
            prefixSumCosts[i+1] = prefixSumCosts[i] + cost[i];
        }

        return recursion(0);
    }
    long recursion(int start){
        //base case
        if(start == n) return 0;

        if (memo[start] != -1)
            return memo[start];
        long ans = Long.MAX_VALUE;

        long remainingCostSum = prefixSumCosts[n] - prefixSumCosts[start];

        for(int right = start; right < n; right++){

            long sumTillRight = prefixSumNums[right+1];
            long costStartToRight = prefixSumCosts[right + 1] - prefixSumCosts[start];

            long remainingCost = recursion(right + 1);

            //long currCost = (sumTillright +(long) k * order) * costStartToRight;
            long currCost = (sumTillRight * costStartToRight)+ (long) k * remainingCostSum;

            long totalCost = remainingCost + currCost;

            ans = Math.min(ans, totalCost);
        }
        return memo[start] = ans;
    }
}