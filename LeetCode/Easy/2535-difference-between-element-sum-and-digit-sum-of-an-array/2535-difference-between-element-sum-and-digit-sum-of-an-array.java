class Solution {
    public int differenceOfSum(int[] nums) {
        int sum = 0;
        for (int num:nums)sum+=num;
        return Math.abs(sum-recursive(nums,0)) ;
    }
    int recursive(int[] nums, int i){
        if(i >= nums.length) return 0;
        int remain = recursive(nums, i + 1);
        
        int digitSum = 0;
        while(nums[i] > 0){
            digitSum += nums[i] % 10;
            nums[i] /= 10;
        }

        return digitSum + remain;
    }
}