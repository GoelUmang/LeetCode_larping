class Solution {
    public int flipLights(int n, int presses) {
        //no button can be pressed so 1
        if(presses == 0) return 1;

        //now if there are one buton then on or off
        if(n == 1) return 2;

        //if preses is 1 then only three states are possible rest there has to be exactly 4 combinations for 2 button
        if(n == 2) return presses == 1 ? 3: 4;
        
        if(presses == 1) return 4;//given example 
        return (presses == 2) ? 7 : 8;
    }

}