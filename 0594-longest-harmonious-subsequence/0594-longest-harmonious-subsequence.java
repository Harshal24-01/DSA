class Solution {
    public int findLHS(int[] nums) {
        int hlength = 0;
        int i = 0, j = 0;

        Arrays.sort(nums);

        while (j < nums.length) {
            if (nums[j] - nums[i] > 1) {
                i++;
            } else {
                if (nums[j] - nums[i] == 1) {
                    hlength = Math.max(j - i + 1, hlength);
                }
                j++;
            }
        }
        return hlength;
    }
}