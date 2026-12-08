class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));
        List<int[]> res = new ArrayList<>();
        int start = intervals[0][0];
        int end = intervals[0][1];
        int n = intervals.length;

        for(int i=1;i<n;i++){
            int start2 = intervals[i][0];
            int end2 = intervals[i][1];

            if(end>=start2) end = Math.max(end,end2);
            else{
                res.add(new int[]{start,end});
                start = start2;
                end = end2;
            }
        }
        res.add(new int[]{start,end});
        return res.toArray(new int[res.size()][]);
    }
}