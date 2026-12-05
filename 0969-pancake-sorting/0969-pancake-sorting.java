class Solution {
    public List<Integer> pancakeSort(int[] arr) {

        List<Integer> ans = new ArrayList<>();
        int n = arr.length;

        for (int i = n - 1; i > 0; i--) {

            int maxIndex = 0;

            // Find maximum element in unsorted portion
            for (int j = 0; j <= i; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }

            // If maximum is already at correct position
            if (maxIndex == i) {
                continue;
            }

            // Bring maximum element to the beginning
            if (maxIndex != 0) {
                reverse(arr, maxIndex);
                ans.add(maxIndex + 1);
            }

            // Move maximum element to its correct position
            reverse(arr, i);
            ans.add(i + 1);
        }

        return ans;
    }

    private void reverse(int[] arr, int k) {

        int left = 0;
        int right = k;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}