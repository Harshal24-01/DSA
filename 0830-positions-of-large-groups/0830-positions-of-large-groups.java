class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> result = new ArrayList<>();

        int i = 0;

        while (i < s.length()) {
            int j = i;

            while (j < s.length() && s.charAt(i) == s.charAt(j)) {
                j++;
            }

            if (j - i >= 3) {
                List<Integer> group = new ArrayList<>();
                group.add(i);
                group.add(j - 1);

                result.add(group);
            }
            i = j;
        }

        return result;
    }
}