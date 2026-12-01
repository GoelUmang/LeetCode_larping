class Solution {
    public int nthUglyNumber(int n) {
        long curr = 1L ;

        TreeSet<Long> treeset = new TreeSet<>();
        treeset.add(curr);

        for(int i = 0 ; i < n ; i++){
            curr = treeset.pollFirst();

            treeset.add(2 * curr);
            treeset.add(3 * curr);
            treeset.add(5 * curr);
        }
        return (int) curr;
    }
}