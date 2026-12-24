class Solution {
    int[] cache ;
    int[] days;
    int[] costs;
    int ans;
    
    public int mincostTickets(int[] days, int[] costs) {
        /*
            passes include the ranges from i to i+(num of days -1) inclusive 
            return the minimum number of dollars ie chose the optimatl(OPTIMAL izikaltu dp)

            1 day pass dp(i+1)
            7 day pss dp(i+7)
            30 day pass(dp i + 30)

        */
        this.days = days;
        this.costs = costs;

        cache = new int[days.length];
        Arrays.fill(cache, -1);
        
        
        return dp(0);
    }
    //dp(i) returns the minimum additional cost required to 
    //cover all remaining travel days starting at index i
    int dp(int i){
        //successfull base case
        if(i == days.length){
            return 0;
        }

        if(cache[i] != -1) return cache[i];
        
        return cache[i] = Math.min(costs[0] + dp(nextChoice(i, 1)), 
                        Math.min(
                            costs[1] +dp(nextChoice(i, 7)),
                            costs[2] + dp(nextChoice(i, 30))
                            ) 
                        );
    }
    int nextChoice(int i, int duration){
        int j = i;
        while(j < days.length && days[j] < duration + days[i]){
            j++;
        }
        return j;
    }
}