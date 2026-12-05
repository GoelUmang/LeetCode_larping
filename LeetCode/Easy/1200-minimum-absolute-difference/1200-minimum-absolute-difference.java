class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        //two pass problem 
        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(arr);
        int minimun = Integer.MAX_VALUE;
        for(int i = 1 ; i < arr.length; i++){
            minimun = Math.min(minimun, arr[i]-arr[i-1]);
        }

        //now which ever matches the minmin add that pair

        for(int i = 1; i < arr.length ; i++){
            List<Integer> temp = new ArrayList<>();
            if(arr[i] - arr[i-1] == minimun){
                temp.add(arr[i-1]);
                temp.add(arr[i]);
                ans.add(temp);
            }
        }
        return ans;
    }
}