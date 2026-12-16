class Solution {
    public int countDigits(int num) {
        return recusive(num, num);
    }
    int recusive(int num, int currNum){
        //for the base case if all the number are done
        if(currNum <= 0) return 0;

        //try solving the furuture calls
        int remaining = recusive(num, currNum/10);

       return (num % (currNum % 10) == 0) ? 1 + remaining : remaining;
    }
}