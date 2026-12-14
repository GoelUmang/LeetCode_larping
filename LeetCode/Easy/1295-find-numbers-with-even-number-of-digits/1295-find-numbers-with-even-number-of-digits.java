class Solution {
    public int findNumbers(int[] nums) {
        return findEven(nums, 0);
    }

    int findEven(int[] nums, int i){
        //base case if eof
        if(i >= nums.length) return 0;

        int remaining = findEven(nums, i + 1);

        int digits = 0;
        int num = nums[i];
        while(num > 0){
            num /= 10;
            digits++;
        }
        return (digits % 2 == 0)? 1+ remaining : remaining;
    }
}