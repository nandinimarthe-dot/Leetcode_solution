class Solution {
    public String countAndSay(int n) {
        String current = "1";

        for (int i = 1; i < n; i++) {
            StringBuilder next = new StringBuilder();
            int len = current.length();

            for (int j = 0; j < len; ) {
                char digit = current.charAt(j);
                int count = 0;

                // Count consecutive identical digits
                while (j < len && current.charAt(j) == digit) {
                    count++;
                    j++;
                }

                // Append the count followed by the digit
                next.append(count).append(digit);
            }

            current = next.toString();
        }

        return current;
    }
}