class Solution {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        ArrayList<Integer> al = new ArrayList<>();
        Arrays.sort(arr);

        int fm = -1;
        int sm = -1;

        for(int i = 0; i < arr.length; i++) {
            if(fm == -1) {
                fm = arr[i];
            }
            else if(arr[i] != fm) {
                sm = arr[i];
                break;
            }
        }
        if(sm==-1)
        {
            al.add(-1);
            return al;
        }

        al.add(fm);
        al.add(sm);

        return al;
    }
}