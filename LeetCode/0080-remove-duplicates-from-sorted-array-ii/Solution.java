class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length <= 2) {
            return nums.length;
        }

        int k = 2; // Slow pointer: next valid write position

        for (int i = 2; i < nums.length; i++) {
            // Only write if current element doesn't match the one two slots behind
            if (nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }
}