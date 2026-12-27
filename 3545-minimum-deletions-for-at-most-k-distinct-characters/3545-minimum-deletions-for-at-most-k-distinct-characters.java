class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'a']++;
        }

        int distinct = 0;
        for(int i=0;i<26;i++){
            if(freq[i]>0) distinct++;
        }
        if(distinct<=k) return 0;

        Arrays.sort(freq);
        int remove = distinct - k;
        int ans = 0;

        for(int i=0;i<26;i++){
            if(remove==0) break;
            if(freq[i]>0){
                ans += freq[i];
                remove--;
            }
        }
        return ans;
    }
}