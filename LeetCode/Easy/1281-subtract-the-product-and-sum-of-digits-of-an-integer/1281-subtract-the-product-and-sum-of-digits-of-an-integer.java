class Solution {
    public int subtractProductAndSum(int n) {
        int p = n, s = n;
        return prod(p) - sum(s);
    }
    int prod(int p){
        if(p == 0) return 1;

        int remaining = prod(p / 10);

        int ans = p % 10;
        return ans * remaining;
    }

    int sum(int s){
        if(s == 0) return 0;
        int remaining = sum(s / 10);

        int ans = s % 10;
        return ans + remaining;
    }
}