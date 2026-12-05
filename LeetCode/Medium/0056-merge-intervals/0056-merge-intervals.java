class Solution {
    public int[][] merge(int[][] intervals) {
        //sort based on the starting point
        //if the end of i and start of j (i < j) is equal or less merge
        List<int[]> ans = new ArrayList<>();

        Arrays.sort(intervals , (a, b) -> Integer.compare(a[0], b[0]));

        for(int[] interval : intervals){
            //if the ans is empty, add the interval
            //if no point of merge , merge
            if(ans.isEmpty() || ans.getLast()[1] < interval[0] ){
                ans.add(interval);
            }else{
                ans.getLast()[1] = Math.max(interval[1],ans.getLast()[1]);
            }
        }
        int[][] mergedArray = new int[ans.size()][2];
        int i = 0;
        for(int[] interval : ans){
            mergedArray[i++] = interval;
        }
        return mergedArray;
    }
}