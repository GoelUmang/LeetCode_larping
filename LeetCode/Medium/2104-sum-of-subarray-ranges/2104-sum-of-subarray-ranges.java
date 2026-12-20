class Solution {
    public long subArrayRanges(int[] nums) {
        //two monotonic stacks
        Deque<Integer> inc = new ArrayDeque<>();
        Deque<Integer> dec = new ArrayDeque<>();

        inc.push(-1);
        dec.push(-1);

        long min = 0;
        long max = 0;
        int n = nums.length;

        for(int i = 0; i < n ; i++){
            //min
            while(inc.peek() != -1 && nums[inc.peek()] >= nums[i]){
                int curr = inc.pop();

                int leftBound = inc.peek();
                int rightBound = i;

                int leftChoice = curr - leftBound;
                int rightChoice = rightBound - curr;

                int freq = leftChoice * rightChoice;

                long contribution = (long)nums[curr] * freq; 
                min += contribution;
            }
            inc.push(i);

            while(dec.peek() != -1 && nums[dec.peek()] <= nums[i]){
                int curr = dec.pop();
            
                int leftBound = dec.peek();
                int rightBound = i;

                int leftChoice = curr - leftBound;
                int rightChoice = rightBound - curr;

                int freq = leftChoice * rightChoice;

                long contribution = (long)nums[curr] * freq;
                max += contribution;
            }
            dec.push(i);
        }

        while(inc.peek() != -1){
            int curr = inc.pop();

            int leftBound = inc.peek();
            int rightBound = n;

            int leftChoice = curr - leftBound;
            int rightChoice = rightBound - curr;

            int freq = leftChoice * rightChoice;

            long contribution = (long)nums[curr] * freq; 
            min += contribution;
        }
        
        while(dec.peek() != -1 ){
            int curr = dec.pop();
            
            int leftBound = dec.peek();
            int rightBound = n;

            int leftChoice = curr - leftBound;
            int rightChoice = rightBound - curr;

            int freq = leftChoice * rightChoice;

            long contribution = (long)nums[curr] * freq;
            max += contribution;
        }
        return max - min;
    }
}