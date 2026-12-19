class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0; 
        for(int i = 0; i < words.length; i++){
            for(int k = 0; k < words[i].length(); k++){
                char wordsChar = words[i].charAt(k);
                if(j < s.length() && (j == s.length() || wordsChar != s.charAt(j))){
                    return false;
                }
                j++;
            }
            if(j == s.length()) return true; 
        }
        return j == s.length();
    }
}