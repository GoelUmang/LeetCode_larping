class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        //have to return the int no present in nums
        //nums is in the range of [1, n]

        //mark the elements at idx i as -1(visited)

        List<Integer> arrList = new ArrayList<>();

        for(int i = 0; i < nums.length ; i++){
            int idx = Math.abs(nums[i]) - 1;
            if(nums[idx] > 0){
                nums[idx] *= -1;
            }
        }

        for(int i = 1; i <= nums.length ; i++){
            //if we see a non zero element add the i
            if(nums[i-1] > 0) arrList.add(i);
        }
        return arrList;
    }
}