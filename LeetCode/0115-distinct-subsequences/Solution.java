class Solution {
    public int numDistinct(String s, String t) {
        int m = s.length();
        int n = t.length();

        if (m < n) {
            return 0;
        }

        int[] dp = new int[n + 1];
        dp[0] = 1; // Empty string t is a subsequence of any prefix of s in 1 way

        for (int i = 0; i < m; i++) {
            char sChar = s.charAt(i);
            // Traverse backward so we don't overwrite dp[j - 1] before using it
            for (int j = n; j >= 1; j--) {
                if (sChar == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }

        return dp[n];
    }
}