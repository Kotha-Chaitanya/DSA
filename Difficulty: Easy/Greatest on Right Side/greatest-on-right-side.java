class Solution {
    static ArrayList<Integer> nextGreatest(int arr[]) {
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
        int p=Integer.MIN_VALUE;
        al.add(0,-1);
        int k=1;
        while(k<arr.length)
        {
          p=  Math.max(p,arr[k-1]);
          al.add(k,p);
          k++;
        }
        Collections.reverse(al);
        return al;
    }
}