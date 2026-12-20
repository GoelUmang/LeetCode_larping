class Solution {
    public int largestRectangleArea(int[] heights) {
            //revision
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);//-1 indicating the out of bound
        int maxArea = 0;
        int n = heights.length;
        
        //we would be maintaing a monotonic increasing array
        //Area of the rectance is height and width
        //width
            //if an element is less that that on top
            //we got the right bound and the left bound is the 
            //element of the stack.peek() or -1 is not 
            
        //height is the stack.pop element;

        for(int i = 0; i < n ; i++){
            //if we encounter the 
            while(stack.peek() != -1 &&
                    heights[stack.peek()] >= heights[i]
                ){
                    int height = heights[stack.pop()];
                    int leftBound = (stack.peek() == -1) ? -1 : stack.peek();
                    //right bound is the i
                    int width = i - leftBound - 1;//boht inclusive
                    maxArea = Math.max(maxArea, height * width);
                }
            stack.push(i);
        }
        //now it might be a case when stack still have elements
        while(stack.peek() != -1){
            int height = heights[stack.pop()];
            int leftBound = (stack.peek() == -1) ? -1 : stack.peek();
            //right bound is the i
            int width = n - leftBound - 1;//boht inclusive
            maxArea = Math.max(maxArea, height * width);
        }
        return maxArea;


        // Stack<Integer> stack = new Stack<>();

        // int ans = 0;
        // for(int i = 0 ; i < heights.length; i++){
        //     //monotonis increasign stack
        //     while(!stack.isEmpty() && heights[stack.peek()] >= heights[i]){
        //         //height is the curr top of stack
        //         int height = heights[stack.pop()];
        //         //but width is the element that is popiing it off = i;
        //         //the element shorter than the height (bigger cant be in histogram)
        //         //if stack is empty ie we have the smallest element so far 
        //         //so for 56 we use 6 as the height and 3-2-1 = 1 as a height for only 6
        //         //but when se sae 1, 5 in stack 
        //         //height = 5 and now i = 4  stack.peek() = 1 index for 1 number 
        //         //and width = i - peek - 1 = 4 - 1 -1. = 2 , which is correct
        //         int width = stack.isEmpty() ? i : i - stack.peek() - 1;
        //         ans = Math.max(ans, height * width);
        //     }
            
        //     stack.push(i);
            
        // }
        // while (!stack.isEmpty()) {
        //     int height = heights[stack.pop()];
        //     int width = stack.isEmpty() ? heights.length : heights.length - stack.peek() - 1;
        //     ans = Math.max(ans, height * width);
        // }
        // return ans;
    }
}