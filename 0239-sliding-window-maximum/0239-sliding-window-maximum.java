class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int resIndex = 0;
        int n = nums.length;
        int[] res = new int[n-k+1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        
        for (int i = 0; i < n; i++) {
            pq.add(new int[]{nums[i], i});

            int windowStart = i - k + 1;

            while (pq.peek()[1] < windowStart) {
                pq.poll();
            }

            if (windowStart >= 0) {
                res[resIndex] = pq.peek()[0];
                resIndex++;
            }
        }
        return res;
    }
}