class Solution {
    int[] memo;
    int[] prereq;
    int[] score;
    int n;
    public int maxProfit(int n, int[][] edges, int[] score) {
        this.score = score;
        this.n = n;

        prereq = new int[n];
        memo = new int[1 << n];
        Arrays.fill(memo, -1);

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }
        return dp(0);
    }
    //dp return the max adional profit 

    int dp(int mask){
        //base case 
        if(mask == (1 << n ) - 1) return 0;

        if(memo[mask] != -1) return memo[mask];

        int position = Integer.bitCount(mask) + 1;
        int ans = 0;

        for(int i = 0; i < n; i++){
            //if alrerady procedded 
            if ((mask & (1 << i)) != 0) continue;
            
            if ((mask & prereq[i]) != prereq[i]) continue;

            int currMax = score[i] * position;

            int nextMask = mask | (1 << i);
            ans = Math.max(ans, currMax + dp(nextMask));
        }
        return memo[mask] = ans;
    }
}