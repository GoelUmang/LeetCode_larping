class Solution {
    public String kthDistinct(String[] arr, int k) {
        // a distinct string present only once
        //we have to return the kth distint string 
        String[] distinct = new String[k];
        Arrays.fill(distinct, "");
        Map<String, Integer> hash = new HashMap<>();
        for(String str : arr){
            hash.put(str, hash.getOrDefault(str, 0) + 1);
        }
        int i = 0;

        for(String str : arr){
            if(hash.get(str) == 1){
                if(i == k) break;
                distinct[i++] = str;
                
            }
        }
        return distinct[k-1];
    }
}