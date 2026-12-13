class Solution {
    public int[] reArrange(int[] arr) {
        // code here
        ArrayList<Integer>al1=new ArrayList<>();
         ArrayList<Integer>al2=new ArrayList<>();
         for(int i=0;i<arr.length;i++)
         {
             if(arr[i]%2==0)
             {
                 al1.add(arr[i]);
             }
             else
             {
                 al2.add(arr[i]);
             }
         }
         int k=0;
         int s=0;
         int p=0;
         while(s<al1.size() && p<al2.size())
         {
             arr[k]=al1.get(s);
             arr[k+1]=al2.get(p);
             s++;
             p++;
             k=k+2;
         }
         return arr;
    }
}