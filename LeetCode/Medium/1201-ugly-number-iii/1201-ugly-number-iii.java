class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a,b), ac = lcm(a , c), bc = lcm(b,c), abc = lcm(ab, c);

        long low = 1;
        long high = 2000000000L;

        while(low < high){
            long mid = low + (high - low)/2;

            long count = mid / a + mid / b + mid / c 
                        -mid / ab - mid / bc - mid / ac 
                        + mid / abc;

            if(count >= n) high = mid;
            else low = mid + 1;
        }
        return (int) high;
    }
    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }
    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}