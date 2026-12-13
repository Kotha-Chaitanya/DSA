class Solution {
    public void replaceElements(int[] arr) {
        // code here
        int nums[]=new int[arr.length];
        for(int i=0;i<arr.length;i++)
        {
            nums[i]=arr[i];
        }
        int n=arr.length;
        for(int i=1;i<n-1;i++)
        {
            arr[i]=nums[i-1]^nums[i+1];
        }
        arr[0]=nums[0]^nums[1];
        arr[n-1]=nums[n-1]^nums[n-2];
    }
}