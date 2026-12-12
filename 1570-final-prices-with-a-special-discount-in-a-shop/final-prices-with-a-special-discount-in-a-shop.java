class Solution {
    public int[] finalPrices(int[] arr) {
        int temp[]=new int[arr.length];
        Stack<Integer> st=new Stack<>();
        for(int i=arr.length-1;i>=0;i--)
        {
            while(!st.isEmpty() && st.peek()>arr[i])
            {
                st.pop();
            }
            if(st.isEmpty())
            {
                temp[i]=arr[i];
            }
            else
            {
                temp[i]=arr[i]-st.peek();
            }
            st.push(arr[i]);
        }
        return temp;
    }
}