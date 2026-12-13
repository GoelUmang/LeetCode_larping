class Solution {
    public String replaceDigits(String s) {
        //Constraints: s length 
        // max ith char 
        //can there be more than 10 
        //will it always follows the syntax

        char[] sToCharArray = s.toCharArray();

        for(int i = 1; i < sToCharArray.length; i+=2){
            sToCharArray[i] = (char)(sToCharArray[i-1] + (sToCharArray[i] - '0'));
        }
        return new String(sToCharArray);

        // THEY SAID TO IMPLEMENT THE SHIFT FN AAAH

    //     StringBuilder sb = new StringBuilder();
    //     for(int i = 0; i < s.length() ; i+=2){
    //         sb.append(s.charAt(i));
    //         if(i+1 < s.length())sb.append(shift(s.charAt(i), s.charAt(i+1)));
    //     }

    //     return sb.toString();

    // }

    // public char shift(char letter , Character digit){
    //     int intDigit = (int)(digit) - 48;
    //     return (char)(letter + intDigit);
    }
}