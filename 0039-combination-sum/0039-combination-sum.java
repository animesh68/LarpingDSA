class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        ltf(candidates,target,0,0,res,new ArrayList<>());
        return res;
    }

    static void ltf(int[] candidates, int target, int idx, int sum, List<List<Integer>> res, List<Integer> diary){
        if(sum==target){
            res.add(new ArrayList<>(diary));
            return;
        }
        // ltf(candidates,target,idx+1,sum,res,diary);
        if(sum>target) return;
        for(int j=idx;j<candidates.length;j++){
            diary.add(candidates[j]);
            sum += candidates[j];

            ltf(candidates,target,j,sum,res,diary);

            diary.remove(diary.size()-1);
            sum -= candidates[j];
        }
    }
}