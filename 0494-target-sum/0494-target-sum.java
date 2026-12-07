
class Solution {

    Integer[][] memo;
    int offset;

    public int findTargetSumWays(int[] nums, int target) {

        int totalSum = 0;

        for(int i=0; i<nums.length; i++) {
            totalSum += nums[i];
        }

        offset = totalSum;

        memo = new Integer[nums.length][2 * totalSum + 1];

        return solve(nums, 0, 0, target);
    }

    public int solve(int[] nums, int index, int sum, int target) {

        if(index == nums.length) {
            if(sum == target) return 1;
            return 0;
        }

        if(memo[index][sum + offset] != null) {
            return memo[index][sum + offset];
        }

        int add = solve(nums, index + 1,
                        sum + nums[index], target);

        int subtract = solve(nums, index + 1,
                             sum - nums[index], target);

        memo[index][sum + offset] = add + subtract;

        return memo[index][sum + offset];
    }
}
