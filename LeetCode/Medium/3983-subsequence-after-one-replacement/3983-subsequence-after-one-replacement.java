class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.length() > t.length()) return false;

        int withReplacement = 0;
        int withoutReplacement = 0;

        for(int i = 0; i < t.length(); i++){
            char curr = t.charAt(i);
            if(curr == s.charAt(withReplacement)){
                withReplacement++;
            }

            withReplacement = Math.max(withReplacement, withoutReplacement + 1);

            if(curr == s.charAt(withoutReplacement)){
                withoutReplacement++;
            }
            if(s.length() == withReplacement) return true;
        }

        return false;
    }
}