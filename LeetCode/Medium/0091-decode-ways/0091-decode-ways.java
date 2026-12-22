class Solution {
    int[] memo;
    String s;
    public int numDecodings(String s) {
        memo= new int[s.length()];
        Arrays.fill(memo, -1);
        this.s = s;
        return dp(0);
    }

    int dp(int i){
        //successful base case 
        if(i == s.length()) return 1;
        if( i > s.length()) return 0;

        //unsuccessfull base case 
        if(s.charAt(i) == '0') return 0;

        if(memo[i] != -1) {
            return memo[i];
        }
        int consumeOne = dp(i+1);
        if(i + 1 < s.length()){
            int first = (s.charAt(i)) - '0';
            int second = s.charAt(i+1) - '0';
            if(first * 10 + second <= 26){
                int consumeTwo = dp(i+2);
                consumeOne += consumeTwo;
            }
        }
        return memo[i] = consumeOne;
    }
}