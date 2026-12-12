class Solution {
    public void sumArray(int[] arr) {
        int ts=0;
        for(int i=0;i<arr.length;i++)
        {
            ts=ts+arr[i];
        }
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=ts-arr[i];
        }
    }
}