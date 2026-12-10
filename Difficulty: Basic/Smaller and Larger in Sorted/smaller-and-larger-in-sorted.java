class Solution {
    int[] getMoreAndLess(int[] arr, int target) {
        int temp[]=new int[2];
        int c1=0;
        int c2=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>=target)
            {
                c1++;
            }
             if(arr[i]<=target)
            {
                c2++;
            }
        }
        temp[0]=c2;
        temp[1]=c1;
        return temp;
        
    }
}