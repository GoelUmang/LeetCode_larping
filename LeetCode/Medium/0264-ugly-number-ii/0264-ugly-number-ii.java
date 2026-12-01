class Solution {
    public int nthUglyNumber(int n) {

        int[] dp =new int[ n];
        dp[0] = 1;
        int numTwo = 2;
        int numThree = 3;
        int numFive = 5;

        int twoPointer = 0, threePointer = 0, fivePointer = 0;

        for(int i = 1; i < n ; i++){
            int next = Math.min(dp[twoPointer] * numTwo,
                    Math.min(dp[threePointer] * numThree , dp[fivePointer] * numFive)
                    );

            //now we have next number to be comming, but now have to update the pointer
            dp[i] = next;
            if(next == dp[twoPointer] * numTwo){
                twoPointer++;
            }
            if(next == dp[threePointer] * numThree){
                threePointer++;
            }
            if(next == dp[fivePointer] * numFive){
                fivePointer++;
            }
        }
        return dp[n-1];

        //treeset form
        // long curr = 1L ;

        // TreeSet<Long> treeset = new TreeSet<>();
        // treeset.add(curr);

        // for(int i = 0 ; i < n ; i++){
        //     curr = treeset.pollFirst();

        //     treeset.add(2 * curr);
        //     treeset.add(3 * curr);
        //     treeset.add(5 * curr);
        // }
        // return (int) curr;
    }
}