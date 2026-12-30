class Solution {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
        int maxLength = 0;
        int i = 0;

        while (i < nums.length) {
            if (nums[i] % 2 != 0 || nums[i] > threshold) {
                i++;
                continue;
            }
            int j = i + 1;
        while (j < nums.length && nums[j] <= threshold && nums[j] % 2 != nums[j - 1] % 2) {
                j++;
            }
            maxLength = Math.max(maxLength, j - i);
            i = j;
        }
        return maxLength;
    }
}