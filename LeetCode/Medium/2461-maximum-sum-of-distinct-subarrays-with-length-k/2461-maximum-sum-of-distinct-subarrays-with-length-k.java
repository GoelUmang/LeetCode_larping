class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int left = 0;
        Set<Integer> set = new HashSet<>();

        long ans = 0;
        long windowSum = 0;
        
        for(int right = 0; right < nums.length; right++){
            //two conditions
            //size should be k and distince
            windowSum += nums[right];
            while(set.contains(nums[right])){
                windowSum -= nums[left];
                set.remove(nums[left++]);
            }
            set.add(nums[right]);
            if(right - left + 1 == k){
                ans = Math.max(ans, windowSum);
                    windowSum -= nums[left];
                    set.remove(nums[left++]);
                }
            }
        return ans;
    }
}