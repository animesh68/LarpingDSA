class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n = position.length;
        int low = 1;
        int high = position[n-1]-position[0];
        int res = 0;

        while(low<=high){
            int guess = (low+high)/2;
            boolean possible = moo(guess,position,m,n);
            if(possible==false) high = guess-1;
            else{
                res = guess;
                low = guess+1;
            }
        }
        return res;
    }
    public boolean moo(int guess, int[] position, int m, int n){
        int ball = 1;
        int prevpos = position[0];
        for(int i=1;i<n;i++){
            int dist = position[i]-prevpos;
            if(dist<guess) continue;
            ball++;
            prevpos = position[i];
        }
        if(ball>=m) return true;
        return false;
    }
}