class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {
        int[] required = new int[26];

        for (char ch : licensePlate.toCharArray()) {
            if (Character.isLetter(ch)) {
                required[Character.toLowerCase(ch) - 'a']++;
            }
        }

        String result = "";

        for (String word : words) {
            int[] freq = new int[26];

            for (char ch : word.toCharArray()) {
                freq[ch - 'a']++;
            }

            boolean complete = true;

            for (int i = 0; i < 26; i++) {
                if (freq[i] < required[i]) {
                    complete = false;
                    break;
                }
            }

            if (complete && (result.isEmpty() || word.length() < result.length())) {
                result = word;
            }
        }

        return result;
    }
}