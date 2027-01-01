class Solution {
    public int longestSubstring(String s, int k) {
        int maxLength = 0;
        for (int target = 1; target <= 26; target++) {
            int[] freq = new int[26];
            int i = 0, j = 0;
            int unique = 0;
            int countK = 0;

            while (j < s.length()) {
                if (unique <= target) {
                    int index = s.charAt(j) - 'a';
                    if (freq[index] == 0) {
                        unique++;
                    }
                    freq[index]++;
                    if (freq[index] == k) {
                        countK++;
                    }
                    j++;
                } else {
                    int index = s.charAt(i) - 'a';
                    if (freq[index] == k) {
                        countK--;
                    }
                    freq[index]--;
                    if (freq[index] == 0) {
                        unique--;
                    }
                    i++;
                }
                if (unique == target && unique == countK) {
                    maxLength = Math.max(maxLength, j - i);
                }
            }
        }
        return maxLength;
    }
}