class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] prefix = new int[n + 1];
        for(int i = 0; i < n ; i++){
            if(lights[i] == 0) continue;
            prefix[Math.max(0, i - lights[i])] += 1;
            prefix[Math.min(n, i + lights[i]+ 1)] -= 1;
        }
        prefix[n] += 1;
        
        int illumated = 0;
        int ans = 0;
        int range = 0;
        for(int i = 0; i <= n; i++){
            illumated += prefix[i];

            if(illumated > 0){
                ans += (range+2)/3;
                range = 0;
            } else range++;
        }
        return ans;
    }
    
}