class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long ans = 0;
        int[] memo = new int[26];
        long[] dp = new long[n];
        Arrays.fill(memo, -1);

        for(int i = 0; i < n; i++){
            int c = s.charAt(i) - 'a' ;
            
            int incContri = i - memo[c];

            // Previous state + current contribution
            dp[i] = (i == 0 ? 0 : dp[i - 1]) + incContri;

            // Accumulate all DP states
            ans += dp[i];

            // Update last occurrence
            memo[c] = i;
        }
        return ans;
    }
}