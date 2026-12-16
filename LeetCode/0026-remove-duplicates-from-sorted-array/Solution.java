class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        // Index where the next unique element will be placed
        int insertIndex = 1;

        for (int i = 1; i < nums.length; i++) {
            // Since the array is sorted, any element different from its predecessor is unique
            if (nums[i] != nums[i - 1]) {
                nums[insertIndex] = nums[i];
                insertIndex++;
            }
        }

        return insertIndex;
    }
}