class Solution {
    public ArrayList<Integer> xorArray(int[] arr) {
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<arr.length-1;i++)
        {
            list.add(arr[i]^arr[i+1]);
        }
        list.add(arr[arr.length-1]);
        return list;
    }
}