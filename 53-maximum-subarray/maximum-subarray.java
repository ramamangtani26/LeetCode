class Solution {
    public int maxSubArray(int[] nums) {
        int cs=nums[0];
        int maxSum=nums[0];
        for(int i=1;i<nums.length;i++){
             cs=Math.max(cs+nums[i],nums[i]);
            maxSum=Math.max(cs,maxSum);
        }
        return maxSum;
    }
}