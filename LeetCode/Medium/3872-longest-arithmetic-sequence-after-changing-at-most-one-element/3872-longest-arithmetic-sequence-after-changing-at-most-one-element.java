class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        //prefix and suffix arrays hold the 
        // {length, common difference}.
        int[][] prefix = new int[n][2], suffix = new int[n][2];

        prefix[0][0] = 1;//a number is a seq
        int ans = 1;
        //precomputing the prefix
        for(int i = 1; i < n; i++){
            int cd = nums[i] - nums[i-1];
            if(i > 1 && cd == prefix[i-1][1]){
                prefix[i][0] = prefix[i-1][0] + 1;
            }else prefix[i][0] = 2;// any two form a seq itself 

            prefix[i][1] = cd;
            ans = Math.max(ans, prefix[i][0]);
        }

        //if are in ap by default return 
        if(ans == n) return ans;

        //if not ie we one atleast one extra element so 
        ans++;
        suffix[n - 1][0] = 1;
        //precomputnjg the sufffix
        for(int i = n - 2; i >=0; i--){
            int cd = nums[i+1] - nums[i];

            if(i < n-2 && cd == suffix[i+1][1]){
                suffix[i][0] = suffix[i+1][0] + 1;
            }else suffix[i][0] = 2;
        
        suffix[i][1] = cd;
        }

        //now loop once to find the longest 
        //case 1 append two element on the left
        //case 2 add two element on the right
        //case 3 bridge two subarray to make long

        for(int i = 1; i < n - 1 ; i++){
            int diff = nums[i+1] - nums[i-1];

            //for this paricular element the next and prev dont form an int so aint no ap here
            if(diff % 2 != 0) continue;

            int cd = diff/2;

            //case 1 append two element on the left
            if(prefix[i-1][1] == cd){
                ans = Math.max(ans, prefix[i-1][0] + 2);
            }

            //case 2 add two element on the right
            if(suffix[i+1][1] == cd){
                ans = Math.max(ans ,  suffix[i+1][0] + 2);
            }

            //case 3 bridge two subarray to make long
            if(prefix[i-1][1] == cd && suffix[i+1][1] == cd){
                ans = Math.max(ans, prefix[i-1][0]+ suffix[i+1][0]+ 1  );
            }

        }
        return ans;
    }

}