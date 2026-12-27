class Solution {
    int[] memo;
    int[] coins;
    int n ;
    int amount;
    int inf;
    public int coinChange(int[] coins, int amount) {
        this.coins = coins;
        n = coins.length;
        inf = amount + 1;

        memo = new int[amount+1];
        Arrays.fill(memo, -1);
        this.amount = amount;
        return (dp(0) == inf) ? -1 : dp(0);
    }

    int dp(int currAmount){
        if(currAmount == amount){
            return 0;
        }

        if(currAmount > amount){
            return inf;
        }        

        if(memo[currAmount] != -1){
            return memo[currAmount];
        }

        int coinsNeeded = inf;

        for(int i = 0; i < n; i++){
            if (coins[i] > amount - currAmount) continue;

            int child = dp(currAmount + coins[i]);
            
            coinsNeeded = Math.min(coinsNeeded, 1 + child);
        }
        return memo[currAmount] = coinsNeeded;
    }
}