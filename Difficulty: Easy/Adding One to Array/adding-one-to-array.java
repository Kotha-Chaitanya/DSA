class Solution {
    ArrayList<Integer> addOne(int[] arr) {
        // code here\
        ArrayList<Integer>al=new ArrayList<>();
        for(int i=arr.length-1;i>=0;i--)
        {
            if(arr[i]<9)
            {
                arr[i]=arr[i]+1;
                break;
            }
            else
            {
               arr[i]=0;
            }
        }
        if(arr[0]==0)
        {
            al.add(1);
        }
        for(int i=0;i<arr.length;i++)
        {
            al.add(arr[i]);
        }
        return al;
    }
}