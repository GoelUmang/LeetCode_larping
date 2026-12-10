class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        //n distint int
        // how large the nums can be 
        // dimension and size of operaitosn
        //ezpz emruate
        //we store the index, value pair,
        //if that value exists, put the i -> new value
        //iterate hashmap and return
        Map<Integer, Integer> map = new HashMap<>();
        
        for(int i = 0; i < nums.length;i++){
            map.put(nums[i],i);
        }

        for(int[] operation : operations){
            int replaceIndex = map.get(operation[0]);
            nums[replaceIndex] = operation[1];
            map.remove(operation[0]);
            map.put(operation[1], replaceIndex);
        }
        return nums;
    }
}