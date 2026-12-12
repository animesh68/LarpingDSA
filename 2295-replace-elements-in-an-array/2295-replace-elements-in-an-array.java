class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;

        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }

        for(int i=0;i<m;i++){
            int s = operations[i][0];
            int d = operations[i][1];

            int idx = map.get(s);
            map.remove(s);
            map.put(d,idx);
        }
        for(int key : map.keySet()) {
            nums[map.get(key)] = key;
        }
        return nums;
    }
}