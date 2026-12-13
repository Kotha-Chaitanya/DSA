class Solution {
    public void swapElements(int[] arr) {
        // code here
        for(int i=0;i<arr.length;i++)
        {
            int j=i+2;
            if(j<arr.length)
            {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            }
            else
            {
                break;
            }
        }
    }
}