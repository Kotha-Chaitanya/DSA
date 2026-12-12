class Solution {
    public int largestRectangleArea(int[] arr) {
       ArrayList<Integer> al=new ArrayList<>();
       Stack<Integer> st=new Stack<>();
       for(int i=arr.length-1;i>=0;i--)
       {
           while(!st.isEmpty() && arr[st.peek()]>=arr[i])
           {
               st.pop();
           }
           if(st.isEmpty())
           {
               al.add(arr.length);
           }
           else
           {
               al.add(st.peek());
           }
           st.push(i);
       }
        Collections.reverse(al);
        ArrayList<Integer> al1=new ArrayList<>();
        Stack<Integer> st1=new Stack<>();
        for(int i=0;i<arr.length;i++)
        {
            while(!st1.isEmpty() && arr[st1.peek()]>=arr[i])
            {
                st1.pop();
            }
            if(st1.isEmpty())
            {
                al1.add(-1);
            }
            else
            {
                al1.add(st1.peek());
            }
            st1.push(i);
        }
     ArrayList<Integer> res=new ArrayList<>();
     int i=0;
     while(i<arr.length)
     {
        int width=al.get(i)-al1.get(i)-1;
        int height=arr[i];
        res.add(width*height);
        i++;
     }
     int max=res.get(0);
     for( i=1;i<res.size();i++)
     {
            if(res.get(i)>max)
            {
                max=res.get(i);
            }
     }
     return max;
    }
}