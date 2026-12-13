class Solution {
    public String replaceDigits(String s) {
        //Constraints: s length 
        // max ith char 
        //can there be more than 10 
        //will it always follows the syntax
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length() ; i+=2){
            sb.append(s.charAt(i));
            if(i+1 < s.length())sb.append(shift(s.charAt(i), s.charAt(i+1)));
        }

        return sb.toString();

    }

    public char shift(char letter , Character digit){
        int intDigit = (int)(digit) - 48;
        return (char)(letter + intDigit);
    }
}