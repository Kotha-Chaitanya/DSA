class Solution {
    void rearrange(int[] arr) {
        int n=arr.length;
        ArrayList<Integer>temp=new ArrayList<>();
        ArrayList<Integer>al=new ArrayList<>();
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>=0)
            {
                temp.add(arr[i]);
            }
        }
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<0)
            {
                al.add(arr[i]);
            }
        }
        int i=0;
        int j=0;
        int k=0;
        while(i<temp.size() && j<al.size())
        {
            arr[k++]=temp.get(i);
            arr[k++]=al.get(j);
            i++;
            j++;
        }
        while(i<temp.size() )
        {
            arr[k++]=temp.get(i);
            i++;
        }
         while(j<al.size())
        {
           arr[k++]=al.get(j);
           j++;
        }
    }
}