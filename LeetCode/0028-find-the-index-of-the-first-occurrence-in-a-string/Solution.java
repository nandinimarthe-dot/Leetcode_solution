class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();

        // Edge case: needle is longer than haystack
        if (m > n) {
            return -1;
        }

        // Only check starting indices where enough characters remain
        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            // All m characters matched
            if (j == m) {
                return i;
            }
        }

        return -1;
    }
}