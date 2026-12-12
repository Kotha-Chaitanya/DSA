class Solution {
    public int[] dupLastIndex(int[] arr) {
        int s[]=new int[2];
        int temp=-1;
        int num=-1;
        for(int i=arr.length-1;i>0;i--)
        {
            if(arr[i]==arr[i-1])
            {
              temp=i;
              num=arr[i];
              break;
            }
        }
        s[0]=temp;
        s[1]=num;
        return s;
    }
}
