class Solution {
    int count=0;
     void find(int[] nums,int ind,int sum,int target){
        if(ind>=nums.length){
            if(sum==target) count++;
        return;
        }
        find(nums,ind+1,sum+nums[ind],target);
        find(nums,ind+1,sum-nums[ind],target);
    }
    public int findTargetSumWays(int[] nums, int target) {
        find(nums,0,0,target);
        return count;
    }
}