class Solution {
    public static void modifyArray(int[] arr) {
        // code here
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<arr.length;i++)
        {
            set.add(arr[i]);
        }
        for(int i=0;i<arr.length;i++)
        {
            if(set.contains(i))
            {
                arr[i]=i;
                set.remove(i);
            }
            else
            {
                arr[i]=-1;
            }
        }
    }
}