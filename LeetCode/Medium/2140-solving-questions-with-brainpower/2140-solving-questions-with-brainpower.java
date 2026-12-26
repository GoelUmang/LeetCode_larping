class Solution {
    // Map<Integer, Long> hash = new HashMap<>();
    long[] memo;
    int n;
    int[][] questions;
    public long mostPoints(int[][] questions) {
        n = questions.length;
        memo = new long[n];
        this.questions = questions;
        Arrays.fill(memo, -1);
        return dp(0);
    }
    long dp(int i){
        //basae case 
        if(i >= n) return 0;

        if(memo[i] != -1) return memo[i];
        
        long take = questions[i][0] + dp(i + questions[i][1] + 1);

        long skip = dp(i + 1);

        return memo[i] = Math.max(take, skip);
    }
    //     //bottom up approach
        
    //     long[] dp = new long[n+1];

    //     for(int i = n-1; i >=0; i--){
    //         int j = i + questions[i][1] + 1;
    //         dp[i] =  Math.max(questions[i][0] + dp[Math.min(j, n)], dp[i + 1]);
    //     }
    //     return dp[0];

    //     //so this is a dp question top down approach
    //     // return dp(0, questions);
    // }

    // public long dp(int i, int[][] arr){
    //     //base case to stay within bounds
    //     if(i >= arr.length) return 0;

    //     if(hash.containsKey(i)){
    //         return hash.get(i);
    //     }

    //     int nextElement = i + arr[i][1] + 1; //ie current element plus the brainpower + 1
    //     hash.put(i, Math.max(
    //         (arr[i][0] + dp(nextElement, arr)),
    //         dp(i+1, arr)
    //     ));

    //     return hash.get(i);
    // }
}