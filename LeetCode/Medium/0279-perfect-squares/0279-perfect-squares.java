class Solution {
    int[] memo;
    int n ;

    
    public int numSquares(int n) {
        memo = new int[n+1];
        Arrays.fill(memo, -1);

        this.n = n;
        return dp(0);
    }
    //dp(i) returns the min num of aditional perfect suqare req to reach n , given that out accumulated sum is currently i
    int dp(int i){
        if(i == n) return 0;
        if(i > n) return n+1;

        if(memo[i] != -1) return memo[i];

        int ans = n+1;
        for (int j = 1; j * j <= n - i; j++) {
            int newSum = i + j*j;
            int childAnswer = dp(newSum);

            ans = Math.min(ans, 1 + childAnswer);
        }
        return memo[i] = ans;
    }
}