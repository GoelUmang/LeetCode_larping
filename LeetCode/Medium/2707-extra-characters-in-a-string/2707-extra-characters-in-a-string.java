class Solution {
    int[] cache;
    String s;
    String[] dictionary;
    public int minExtraChar(String s, String[] dictionary) {
        this.s = s;
        this.dictionary = dictionary;

        cache = new int[s.length()];
        Arrays.fill(cache, -1);

        return dp(0);
    }

    int dp(int i){
        //successfull base case 
        if(i == s.length()){
            return 0;
        }

        if(cache[i] != -1){
            return cache[i];
        }
        int ans = dp(i+1) + 1;//if we by deafult skip

        
        for(String str : dictionary){
            //match
            if(s.startsWith(str, i)){
                int take = dp(i + str.length());
                ans = Math.min(ans, take);
            }
        }
        return cache[i] = ans;
    }
}