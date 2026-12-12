class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int low = 0;
        int high = n-1;
        int area = 0;
        int res = 0;

        while(low<high){
            area = (high-low)*Math.min(height[low],height[high]);
            res = Math.max(res,area);
            if(height[low]<height[high]) low++;
            else high--;
        }
        return res;
    }
}