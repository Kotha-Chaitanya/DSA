class Solution {
    int KthMissingElement(int arr[], int k) {
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> al = new ArrayList<>();

        int n = arr[arr.length-1];

        for(int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        for(int i = arr[0]; i < n; i++) {
            if(!set.contains(i)) {
                al.add(i);
            }
        }

        if(al.size() < k)
            return -1;

        return al.get(k-1);
    }
}