class Solution {
    public boolean isPalindrome(int x) {
        // Negative numbers are not palindromes.
        // Numbers ending in 0 (except 0 itself) cannot be palindromes.
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int revertedNumber = 0;
        while (x > revertedNumber) {
            revertedNumber = revertedNumber * 10 + x % 10;
            x /= 10;
        }

        // For even length numbers: x == revertedNumber (e.g., 1221 -> x = 12, reverted = 12)
        // For odd length numbers: x == revertedNumber / 10 (e.g., 12321 -> x = 12, reverted = 123)
        return x == revertedNumber || x == revertedNumber / 10;
    }
}
