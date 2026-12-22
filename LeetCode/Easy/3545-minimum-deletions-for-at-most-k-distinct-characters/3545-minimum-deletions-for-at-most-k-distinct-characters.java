class Solution {
    public int minDeletion(String s, int k) {
        //have freq
        //if unique is > k 
        // remove the min
        int[] freq = new int[26];
        int distinct = 0;
        int ans = 0;
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for(char c : s.toCharArray()){
            //if the freq is 0 ie we have the distinct 
            //if(freq[c-'a'] == 0) distinct++;
            freq[c-'a']++;
        }
        Arrays.sort(freq);
        for(int i = 0; i < 26 - k ; i++){
            ans += freq[i];
        }
        // for(int fre : freq){
        //     if(fre != 0) heap.offer(fre);
        // }
        // //if (distinct > k) remove the most occuring one 
        // while(distinct > k){
        //     ans += heap.poll();
        //     distinct--;
        // }
        return ans;
    }
}