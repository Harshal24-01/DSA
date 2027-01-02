class Solution {
    public boolean isOverlapped(int[] int1, int[] int2) {
        return int1[1] >= int2[0] && int2[1] >= int1[0];
    }
    public int[][] merge(int[][] intervals) {
        List<int[]> list = new ArrayList<>();
        for (int[] interval : intervals) {
            list.add(interval);
        }

        boolean isMergedHappened = true;

        while (isMergedHappened) {

            isMergedHappened = false;

            for (int i = 0; i < list.size(); i++) {
               int j = i + 1;
                while (j < list.size()) {
                    int[] int1 = list.get(i);
                    int[] int2 = list.get(j);

                    if (isOverlapped(int1, int2)) {
                        int1[0] = Math.min(int1[0], int2[0]);
                        int1[1] = Math.max(int1[1], int2[1]);

                        list.remove(j);

                        isMergedHappened = true;
                    } else {
                        j = j + 1;
                    }
                }
            }
        }
        int[][] res = new int[list.size()][2];
        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i);
        }
        return res;
    }
}