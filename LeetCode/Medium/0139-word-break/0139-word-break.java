class Solution {
    Boolean[] memo;
    int len;
    String s;
    List<String> wordDict;
    public boolean wordBreak(String s, List<String> wordDict) {
        //
        len = s.length();
        this.s = s;
        this.wordDict = wordDict;
        memo = new Boolean[len];

        return dp(0);
    }

    boolean dp(int i){
        //successfull base case
        if(i == len) return true;

        //unsuccessfull base case
        //if(i > len) return false;

        //memo
        if(memo[i] != null){
            return memo[i];
        }
        
        for(String str : wordDict){
            if(s.startsWith(str, i) && dp(i + str.length())){
                return memo[i] = true;
            }
        }
        return memo[i] = false;
    }
}