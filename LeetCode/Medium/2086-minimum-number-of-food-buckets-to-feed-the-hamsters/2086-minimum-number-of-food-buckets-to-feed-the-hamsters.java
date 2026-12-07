class Solution {
    public int minimumBuckets(String hamsters) {
        //for each donut 
        //check if current is h and next()i+1 is . place it over there else check the i - 1
        //StringBuilder sb = new StringBuilder(hamsters);
        int minBucket = 0;
        int n = hamsters.length();
        for(int i = 0 ; i < n ;i++){
            char c = hamsters.charAt(i);
            //more elegant way
            if(c == 'H'){
                if(i + 1 < n && hamsters.charAt(i+1) == '.'){
                    minBucket++;
                    i+=2;
                }else if(i-1 >= 0 && hamsters.charAt(i-1) == '.'){
                    minBucket++;
                }else return -1;
            }
            // if(c=='.')continue;
            // else{
            //     if(i + 1 < n && sb.charAt(i+1) =='f'){
            //         continue;
            //     }
            //     else if (i - 1 > 0 && sb.charAt(i-1) =='f')continue;
            //     else if(i + 1 < n && sb.charAt(i+1) == '.'){
            //         sb.setCharAt(i+1, 'f'); 
            //         i++;
            //         minBucket++;
            //     }
            //     else if(i-1 >= 0 && sb.charAt(i-1) == '.'){
            //         sb.setCharAt(i-1, 'f'); 
            //         minBucket++;
            //     }else return -1;
            // }
        }
        return minBucket;
    }
}