class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(m>n) return "";

        HashMap<Character,Integer> have = new HashMap<>();
        HashMap<Character,Integer> need = new HashMap<>();

        for(int i=0;i<m;i++){
            char ch = t.charAt(i);
            need.put(ch,need.getOrDefault(ch,0)+1);
        }

        int low = 0;
        int high = 0;
        int minlength = Integer.MAX_VALUE;
        int start = 0;
        int matched = 0;
        int required = need.size();

        while(high<n){
            char ch = s.charAt(high);
            have.put(ch,have.getOrDefault(ch,0)+1);
            if(need.containsKey(ch) && have.get(ch).intValue() == need.get(ch).intValue()) matched++;
            while(matched == required){
                if(high-low+1<minlength){
                    minlength = high-low+1;
                    start = low;
                }
                char cl = s.charAt(low);
                have.put(cl, have.get(cl) - 1);

                if (need.containsKey(cl) && have.get(cl).intValue() < need.get(cl).intValue()) {
                    matched--;
                }
                low++;
            }
            high++;
        }
        if(minlength==Integer.MAX_VALUE) return "";
        return s.substring(start,start+minlength);
    }
}