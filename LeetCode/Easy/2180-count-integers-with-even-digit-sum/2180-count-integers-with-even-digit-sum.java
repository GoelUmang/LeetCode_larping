class Solution {
    public int countEven(int num) {
        return recusive(num,2);
    }
    int recusive(int num, int curr){
        //base stop case
        if(curr > num) return 0;
        
        //my child will gvie me rest of the ans
        int remaining = recusive(num, curr + 1);

        int sumOfDigits = 0;
        while(curr > 0){
            sumOfDigits += curr % 10;
            curr /= 10;
        }
        return (sumOfDigits % 2 == 0) ? 1 + remaining : remaining;
    }
}