class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int max=Integer.MIN_VALUE;
        int curr=0;
        for(int i=0;i<nums.length;i++)
        {
            curr=Math.max(nums[i],curr+nums[i]);
            max=Math.max(curr,max);
        }
        int min=Integer.MAX_VALUE;
        int pre=0;
        for(int i=0;i<nums.length;i++)
        {
            pre=Math.min(nums[i],pre+nums[i]);
            min=Math.min(pre,min);
        }
        int tot=0;
        for(int i=0;i<nums.length;i++)
        {
            tot=tot+nums[i];
        }
       if (tot == min) {
            return max;
       }

    return Math.max(max, tot - min);

       

    }
}