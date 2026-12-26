class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        //only unique will be one or the ones with off freq;
        int[] memo = new int[101];

        for(int bulb : bulbs){
            memo[bulb]++;
        }

        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i < memo.length; i++){
            int freq = memo[i];
            if(freq % 2 != 0) ans.add(i);
        }
        return ans;
    }
}