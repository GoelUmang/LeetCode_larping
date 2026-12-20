class Solution {
    public int sumSubarrayMins(int[] arr) {
        long modulo = 1000000007;
        long ans = 0;
        int n = arr.length;

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);

        //Monotonically increseing stack;

        for(int i = 0; i < n; i++){
            while(stack.peek() != -1 && arr[stack.peek()] >= arr[i]){
                int curr = stack.pop();
                int leftBound = stack.peek();
                int rightBound = i;

                int leftChoices = curr - leftBound;//i of the left
                int rightChoices = rightBound - curr;
                int freq = leftChoices * rightChoices;

                long contribution = (long)(arr[curr]) * freq;
                ans += contribution;
            }
            stack.push(i);
        }

        //now if there is something left in stack, it is monotonically inc
        while(stack.peek() != -1){
            int curr = stack.pop();
            int leftBound = stack.peek();
            int rightBound = n;

            int leftChoices = curr - leftBound;//i of the left
            int rightChoices = rightBound - curr;

            long freq = (long)(arr[curr] * leftChoices * rightChoices);
            ans += freq;
        }
        return (int)(ans % modulo) ;
    }
}