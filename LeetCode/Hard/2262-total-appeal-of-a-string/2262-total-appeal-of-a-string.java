class Solution {
    public long appealSum(String s) {
        /*
            Constraints to be asked: 
                can there be a num ior non char vkaue
                max length of the string
                min length 
                 better whats the range of the slengh
                 // upper case letter? 
        */

        //store the unique count where the char is
        int[] uniqueFreq = new int[26];
        Arrays.fill(uniqueFreq, -1);

        long totalAppealSum = 0; //to be returned
        long states = 0;
        int length = s.length();
        //work to be done
        
        for(int i = 0; i < length; i++){
            //getting if the curr element with contribute or not 
            //from start till i 
            int charValue = s.charAt(i) - 'a'; // -a because the scontrainsts say lower case english letters only
            int contribution = i - uniqueFreq[charValue];
            states += contribution;
            totalAppealSum += states;
            uniqueFreq[charValue] = i;
        }
        return totalAppealSum;

    }
}