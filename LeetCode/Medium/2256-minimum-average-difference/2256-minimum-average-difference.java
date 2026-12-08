class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if (n == 1) return 0;
        long minAvg = Integer.MAX_VALUE;
        int index = 0;
        long sum = 0, prefixSum = 0;
        for(int num : nums) sum += num;

        for(int i = 0; i < n; i++){
            prefixSum += nums[i];

            long left = prefixSum /(i + 1);

            long right = sum - prefixSum ;
            if(i != n-1) right /= (n - i - 1);

            long diff = Math.abs(left - right);

            if(diff < minAvg){
                minAvg = diff;
                index = i;
            }
        }
        return index;
        // long[] fromStart = new long[n];
        // fromStart[0] = nums[0];

        // for(int i = 1 ; i < n ; i++){
        //     fromStart[i] = fromStart[i - 1] + nums[i];
        // }

        // long[] fromEnd = new long[n];
        // fromEnd[n-1] = nums[n-1];

        // for(int j = n - 2 ; j >= 0 ; j--){
        //     fromEnd[j] = fromEnd[j+1] + nums[j];
        // }

        

        // // fromStart = [2 , 7, 10, 19, 24, 27]
        // // fromEnd   =[27 ,25, 20, 17,  8,  3]
        // for(int i = 0; i < n ; i++){
        //     long rightAvg = (i == n - 1) ? 0 : fromEnd[i + 1] / (n - i - 1);
        //     long diff = Math.abs(fromStart[i] / (i + 1) - rightAvg);
        //     if(diff < minAvg){
        //         minAvg = diff;
        //         index = i;
        //     }
        // }
        // return index;
    }
}