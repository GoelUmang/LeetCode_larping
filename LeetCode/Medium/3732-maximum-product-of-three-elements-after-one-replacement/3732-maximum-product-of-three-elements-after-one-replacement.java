class Solution {
    public long maxProduct(int[] nums) {
        //edge case is 0
        //have the abs value to max two with their sign
        //
        int topOne = 0;
        int topTwo = 0;
        for(int num : nums){
            if(Math.abs(num) > Math.abs(topOne)){
                topTwo = topOne;
                topOne = num;
            }
            else if(Math.abs(num) >= Math.abs(topTwo)){
                topTwo = num;
            }
        }
        long pair = (long) topOne * topTwo;
        if(pair == 0) return 0;
        return (pair < 0) ? pair * -100000 : pair * 100000 ;
    }
}