class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int low = 0;
        int high = n-1;
        int maxlow = 0;
        int maxhigh = 0;
        int count = 0;

        while(low<=high){
            if(maxlow<maxhigh){
                maxlow = Math.max(maxlow,height[low]);
                count += maxlow-height[low];
                low++;
            }
            else{
                maxhigh = Math.max(maxhigh,height[high]);
                count += maxhigh-height[high];
                high--;
            }
        }
        return count;
    }
}