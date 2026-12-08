class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        int n = piles.length;
        int res = 0;
        for(int i=0;i<n;i++){
            high = Math.max(piles[i],high);
        }

        while(low<=high){
            int guess = (low+high)/2;
            long hours = time(guess,piles,n);
            if(hours>h) low=guess+1;
            else{
                res = guess;
                high = guess-1;
            }
        }
        return res;
    }
    public long time(int guess, int[] piles, int n){
        long h = 0;
        for(int i=0;i<n;i++){
            h += piles[i]/guess;
            if(piles[i]%guess != 0) h++;
        }
        return h;
    }
}