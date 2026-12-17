
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        Arrays.sort(candidates);

        backtrack(candidates, ans, temp, target, 0, 0);

        return ans;
    }

    public void backtrack(int[] candidates, List<List<Integer>> ans,
                          List<Integer> temp, int target, int sum, int start) {

        if(sum == target) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for(int i = start; i < candidates.length; i++) {

            if(i > start && candidates[i] == candidates[i-1]) {
                continue;
            }

            if(sum + candidates[i] > target) {
                break;
            }

            temp.add(candidates[i]);

            backtrack(candidates, ans, temp, target,
                      sum + candidates[i], i + 1);

            temp.remove(temp.size() - 1);
        }
    }
}
