class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int n = nums.length;
        int low = 1;
        int high = -1;
        int res = 0;

        for(int i=0;i<n;i++){
            high = Math.max(high,nums[i]);
        }

        while(low<=high){
            int guess = (low+high)/2;
            int rem = getrem(guess,nums,n);
            if(rem>threshold) low=guess+1;
            else{
                res = guess;
                high = guess-1;
            }
        }
        return res;
    }
    public int getrem(int guess, int[] nums, int n){
        int rem = 0;
        for(int i=0;i<n;i++){
            rem += Math.ceil((double)nums[i]/guess);
        }
        return rem;
    }
}