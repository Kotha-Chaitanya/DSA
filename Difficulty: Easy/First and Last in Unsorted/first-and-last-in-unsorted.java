class Solution {
    public ArrayList<Integer> findIndex(int[] arr, int key) {
        ArrayList<Integer> al = new ArrayList<>();

        int first = -1, last = -1;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == key) {
                if(first == -1) {
                    first = i;
                }
                last = i;
            }
        }

        al.add(first);
        al.add(last);

        return al;
    }
}