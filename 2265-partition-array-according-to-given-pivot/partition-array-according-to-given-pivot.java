class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        ArrayList<Integer> l1=new ArrayList<>();
         ArrayList<Integer> l2 =new ArrayList<>();
          ArrayList<Integer> l3=new ArrayList<>();
          int arr[]=new int[nums.length];
          for(int i=0;i<nums.length;i++)
          {
            if(nums[i]<pivot)
            {
                l1.add(nums[i]);
            }
            else if(nums[i]==pivot)
            {
                l2.add(nums[i]);
            }
            else
            {
                l3.add(nums[i]);
            }
        }
        int k=0;
        for(int i=0;i<l1.size();i++)
        {
            arr[k]=l1.get(i);
            k++;
            
        }
        for(int i=0;i<l2.size();i++)
        {
            arr[k++]=l2.get(i);
            
        }
        for(int i=0;i<l3.size();i++)
        {
            arr[k++]=l3.get(i);
            
        }

        return arr;
    }
}