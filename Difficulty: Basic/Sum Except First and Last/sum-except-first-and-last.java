class Solution {
    public int sumExceptFirstLast(int[] arr) {
        int s=0;
       for(int i=1;i<arr.length-1;i++)
       {
           s=s+arr[i];
       }
        return s;
    }
}