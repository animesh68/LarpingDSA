class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return solve(nums,target,0,0);
    }

    HashMap<String, Integer> dp = new HashMap<>();

    public int solve(int[] nums, int target, int idx, int sum){
        if(idx == nums.length){
            if(sum==target) return 1;
            return 0;
        }
        String key = idx + "," + sum;

        if(dp.containsKey(key)) {
            return dp.get(key);
        }
        int add = solve(nums,target,idx+1,sum+nums[idx]);
        int sub = solve(nums,target,idx+1,sum-nums[idx]);
        dp.put(key,add+sub);
        return add+sub;
    }
}