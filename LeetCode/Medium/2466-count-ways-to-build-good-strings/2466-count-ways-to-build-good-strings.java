class Solution {
    long[] memo;
    int low, high, zero, one;
    public int countGoodStrings(int low, int high, int zero, int one) {
        this.high = high;
        this.low = low;
        this.zero = zero;
        this.one = one;
        memo = new long[high + 1];
        Arrays.fill(memo, -1);
        return dp(0);
    }
    
    int dp(int i){
        //Base case for stoping 
        if(i > high) return 0; //high is included in the range;

        if(memo[i] != -1) return (int)memo[i];

        int currContri = (i >= low) ? 1 : 0;//current contri

        return (int) (memo[i] = (currContri + dp(i + zero) + dp(i + one)) % 1000000007);

    }
}