class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        ArrayList<Integer>al=new ArrayList<>();
        int i=0;
        int j=arr.length-1;
        while(i<=j)
        {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        int max=Integer.MIN_VALUE;
        for(int k=0;k<arr.length;k++)
        {
            if(arr[k]>=max)
            {
                max=arr[k];
                al.add(arr[k]);
            }
        }
        Collections.reverse(al);
        return al;
    }
}