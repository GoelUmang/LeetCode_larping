class Solution {
    public String kthDistinct(String[] arr, int k) {
        // a distinct string present only once
        //we have to return the kth distint string 
        Map<String, Integer> hash = new HashMap<>();
        for(String str : arr){
            hash.put(str, hash.getOrDefault(str, 0) + 1);
        }
        int i = 1;

        for(String str : arr){
            if(hash.get(str) == 1){
                if(i++ == k) return str;    
            }
        }
        return "";
    }
}