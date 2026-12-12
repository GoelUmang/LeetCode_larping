class Solution {
    int i;
    public String decodeString(String s) {
        i = 0;
        return buildString(s).toString();
    }

    public StringBuilder buildString(String s) {
        StringBuilder sb = new StringBuilder();
        //Continuation condition
        while ( i < s.length() && s.charAt(i) != ']') {
            if (Character.isDigit(s.charAt(i))) {
                int val = 0;
                while (i < s.length() &&
                       Character.isDigit(s.charAt(i))) {
                    val = val * 10 + (s.charAt(i) - '0');
                    i++;
                }
                // Decode the nested expression
                i++;
                StringBuilder nested = buildString(s);
                i++;
                //Repeat and append nested
                for(int i = 0 ; i < val; i++){
                    sb.append(nested);
                }
            } else {
                sb.append(s.charAt(i));
                i++;
            }
        }
        return sb;
    }
}
