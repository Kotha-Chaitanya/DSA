class Solution {
    public ArrayList<Integer> distDigit(int[] arr) {
        ArrayList<Integer> list=new ArrayList<>();
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<arr.length;i++)
        {
            int num=arr[i];
            if(num==0)
            {
                list.add(num);
            }
            while(num>0)
            {
                set.add(num%10);
                num=num/10;
            }
        }
        for(int num:set)
        {
            list.add(num);
        }
        Collections.sort(list);
        return list;
        
    }
};