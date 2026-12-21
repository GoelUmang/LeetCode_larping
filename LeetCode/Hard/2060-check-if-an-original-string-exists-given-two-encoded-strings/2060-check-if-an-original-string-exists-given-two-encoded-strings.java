class Solution {
    char[] s1;
    char[] s2;
    int n;
    int m;
    int offset = 999;
    Boolean[][][] memo;
    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1.toCharArray();
        this.s2 = s2.toCharArray();

        n = this.s1.length;
        m = this.s2.length;
        memo = new Boolean[n+1][m+1][1999];//-999 to +999
        //diff is unamanched char(digits) in s1 or s2 
        // -ve means in s2 and + means in s1

        return recursion(0, 0, 0);
    }

    boolean recursion(int i, int j, int diff) {
        // Base case
        if (i == n && j == m) return diff == 0;
        int idx = diff + offset;

        if (memo[i][j][idx] != null){
            return memo[i][j][idx];
        }

        // Case1 s1[i] is a digit
        // Explore all possible numbers, e.g. 1, 12, 123
        if (i < n && Character.isDigit(s1[i])) {
            int num = 0;

            for (int k = i; (k < n && Character.isDigit(s1[k]) ); k++) {
                num = num * 10 + (s1[k] - '0');

                if (recursion(k + 1, j, diff + num))
                    return memo[i][j][idx] = true;
            }
        }

        // Case 2: s2[j] is a digit
        if (j < m && Character.isDigit(s2[j])) {
            int num = 0;

            for (int k = j; k < m && Character.isDigit(s2[k]); k++) {
                num = num * 10 + (s2[k] - '0');

                if (recursion(i, k + 1, diff - num))
                    return memo[i][j][idx] = true;
            }
        }

        // Case 3: diff > 0 and s2[j] is a letter
        if (diff > 0 && j < m && Character.isLetter(s2[j])) {
            if (recursion(i, j + 1, diff - 1))
                return memo[i][j][idx] = true;
        }
        // Case 4: diff < 0 and s1[i] is a letter
        if (diff < 0 && i < n && Character.isLetter(s1[i])) {
            if (recursion(i + 1, j, diff + 1))
                return memo[i][j][idx] = true;
        }
        // Case 5: diff == 0 and both are matching letters
        if (diff == 0 && i < n && j < m && Character.isLetter(s1[i]) && s1[i] == s2[j]) {
            if (recursion(i + 1, j + 1, diff))
                return memo[i][j][idx] = true;
        }
        return memo[i][j][idx] = false;
    }
}