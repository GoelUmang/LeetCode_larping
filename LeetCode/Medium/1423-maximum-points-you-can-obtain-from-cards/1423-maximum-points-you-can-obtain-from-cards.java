class Solution {
    public int maxScore(int[] cardPoints, int k) {
        /*
        constraints : 
            size of cardPoints : 10^5;
            how large can the k be : size of cardPoints or less
            how big can the cardPoints[i] be : 10^4;
            will it overflow : no

        Goal
            return the max score using the optimal stratergy
            or 
            having the subarray of n - k length;
            return the min;
            total - min = max;
        */
        // find the total sum
        int totalSum = 0;
        for(int cardPoint : cardPoints){
            totalSum += cardPoint;
        }
        if(k == cardPoints.length) return totalSum;
        // new problem,  find the subarray with min sum
        // store the max of total - min as the ans for each subarray
        int windowSum = 0;
        int left = 0;
        int maximumPoints = 0;
        for(int right = 0; right < cardPoints.length; right++){
            windowSum += cardPoints[right];
            //if we have reached the windowSize
            if(right - left + 1 == cardPoints.length - k ){
                maximumPoints = Math.max(maximumPoints, totalSum - windowSum);
                windowSum -= cardPoints[left];
                left++;
            }
        }

        return maximumPoints;
    }
}