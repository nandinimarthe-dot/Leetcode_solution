class Solution {
    public int divide(int dividend, int divisor) {
        // Edge case: only possible 32-bit signed integer overflow
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Determine if the final result should be negative (true if signs differ)
        boolean isNegative = (dividend < 0) ^ (divisor < 0);

        // Convert both numbers to negative to prevent overflow (since |MIN_VALUE| > |MAX_VALUE|)
        int a = dividend > 0 ? -dividend : dividend;
        int b = divisor > 0 ? -divisor : divisor;

        int quotient = 0;

        // Since both a and b are negative, "a <= b" means |a| >= |b|
        while (a <= b) {
            int value = b;
            int multiple = 1;

            // Double 'value' as long as it doesn't overflow past Integer.MIN_VALUE / 2
            // and still fits within 'a' (value + value >= a)
            while (value >= (Integer.MIN_VALUE >> 1) && a <= (value << 1)) {
                value <<= 1;
                multiple <<= 1;
            }

            a -= value;
            quotient += multiple;
        }

        return isNegative ? -quotient : quotient;
    }
}