class Solution {
    public int timeRequiredToBuy(int[] arr, int k) {
        Queue<Integer> q = new LinkedList<>();
          for (int i = 0; i < arr.length; i++) {
        q.offer(i);
    }

    int c = 0;

    while (!q.isEmpty()) {
        int idx = q.poll();

        arr[idx] -= 1;
        c++;

        if (arr[idx] > 0) {
            q.add(idx);
        }

        if (idx == k && arr[idx] == 0) {
            return c;
        }
    }

    return c;

    }
}