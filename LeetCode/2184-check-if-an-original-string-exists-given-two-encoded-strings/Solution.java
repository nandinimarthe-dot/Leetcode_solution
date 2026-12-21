class Solution {
    private static final int OFFSET = 1000;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        memo = new Boolean[n1 + 1][n2 + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        if (memo[i][j][diff + OFFSET] != null) {
            return memo[i][j][diff + OFFSET];
        }

        boolean possible = false;

        // 1. Expand consecutive digits in s1
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    possible = true;
                    break;
                }
            }
        }
        // 2. Expand consecutive digits in s2
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    possible = true;
                    break;
                }
            }
        }
        // 3. Consume a character from s2 against s1's wildcard buffer
        else if (diff > 0) {
            if (j < n2) {
                possible = dfs(s1, s2, i, j + 1, diff - 1);
            }
        }
        // 4. Consume a character from s1 against s2's wildcard buffer
        else if (diff < 0) {
            if (i < n1) {
                possible = dfs(s1, s2, i + 1, j, diff + 1);
            }
        }
        // 5. Aligned: both letters must match exactly
        else if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
            possible = dfs(s1, s2, i + 1, j + 1, 0);
        }

        memo[i][j][diff + OFFSET] = possible;
        return possible;
    }
}