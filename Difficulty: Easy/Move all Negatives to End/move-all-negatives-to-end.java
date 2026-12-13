class Solution {
    public void segregateElements(int[] arr) {
        int n = arr.length;
        int[] temp = new int[n];
        int j = 0;

        // 1. Copy all non-negative elements (>= 0) first
        for (int i = 0; i < n; i++) {
            if (arr[i] >= 0) {
                temp[j++] = arr[i];
            }
        }

        // 2. Copy all negative elements (< 0) next
        for (int i = 0; i < n; i++) {
            if (arr[i] < 0) {
                temp[j++] = arr[i];
            }
        }

        // 3. Copy back into the original array
        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        }
    }
}
