class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        //use the string contians fn to detmine 
        Map<Character, Set<Character>> hash = new HashMap<>();
        for(char[] map : mappings){
            hash.computeIfAbsent(map[0], k -> new HashSet<>()).add(map[1]);
        }

        
        for(int i = 0; i <= s.length() - sub.length(); i++){
            for(int j = 0; j < sub.length(); j++){
                if(s.charAt(i+j) != sub.charAt(j) &&
                    (!hash.containsKey(sub.charAt(j))
                    || !hash.get(sub.charAt(j)).contains(s.charAt(i + j)))
                ){
                    break;
                }
                if(j == sub.length() - 1) return true;
            }
        }
        //if this reaches
        return false;
    }
}