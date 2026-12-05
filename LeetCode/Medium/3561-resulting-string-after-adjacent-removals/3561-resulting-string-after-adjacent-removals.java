class Solution {
    public String resultingString(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0 ; i < s.length() ; i++){
            //whiel check
            char curr = s.charAt(i);
            if(!stack.isEmpty() && check(stack.peek(), curr)){
                stack.pop();
                continue;
            }
            stack.push(curr);
            //push
        }
        
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.removeLast());
        }
        return result.toString();
    }

    boolean check(char stackTop, char curr){
        char prev, next;
        //if curr is a ie 0 we need prev to be z;
        if(curr == 'a'){
            prev = 'z';
        }else prev = (char)(curr - 1);

        if(curr == 'z'){
            next = 'a';
        }else next = (char)(curr + 1);

        return(stackTop == prev || stackTop == next);
    }
}