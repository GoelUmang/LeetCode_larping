class Solution {
    public int numberOfSteps(int num) {

        //solve using recursion

        //base case : 
        if(num == 0) return 0;

        if(num % 2 == 0){
            return 1 + numberOfSteps(num / 2);
        }
        return 1 + numberOfSteps(num - 1);
        // int count = 0;
        // if (num == 0) return count; 
        // while (num > 0){
        //     if (num % 2 ==0 ){ // even
        //     num = num/2;
        //     count++;
        //     }
        //     else {
        //     num -= 1;
        //     count++;
        //     }
        // }return count;
    }
}