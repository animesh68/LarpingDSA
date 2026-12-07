class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return solve(nums,target,0,0);
    }
    public int solve(int[] nums, int target, int idx, int sum){
        if(idx == nums.length){
            if(sum==target) return 1;
            return 0;
        }

        int add = solve(nums,target,idx+1,sum+nums[idx]);
        int sub = solve(nums,target,idx+1,sum-nums[idx]);

        return add+sub;
    }
}