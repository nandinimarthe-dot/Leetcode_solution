import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        int n = s.length();

        // A valid IPv4 address has 4 segments, each 1 to 3 digits long
        if (n < 4 || n > 12) {
            return result;
        }

        backtrack(s, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(String s, int start, int segmentCount, StringBuilder path, List<String> result) {
        if (segmentCount == 4) {
            if (start == s.length()) {
                result.add(path.toString());
            }
            return;
        }

        // Pruning: ensure remaining digits can fit in the remaining segments
        int remainingChars = s.length() - start;
        int remainingSegments = 4 - segmentCount;
        if (remainingChars < remainingSegments || remainingChars > remainingSegments * 3) {
            return;
        }

        int savedLen = path.length();
        int value = 0;

        for (int len = 1; len <= 3 && start + len <= s.length(); len++) {
            // Leading zeros are invalid for multi-digit segments
            if (len > 1 && s.charAt(start) == '0') {
                break;
            }

            value = value * 10 + (s.charAt(start + len - 1) - '0');
            if (value > 255) {
                break;
            }

            if (segmentCount > 0) {
                path.append('.');
            }
            path.append(value);

            backtrack(s, start + len, segmentCount + 1, path, result);

            // Backtrack by restoring StringBuilder length
            path.setLength(savedLen);
        }
    }
}