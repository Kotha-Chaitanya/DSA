class Solution {
    public int minAdjDiff(int[] arr) {
        // code here
        int diff;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            diff=Math.abs(arr[i]-arr[(i+1)%arr.length]);
            min=Math.min(min,diff);
        }
        return min;
    }
}