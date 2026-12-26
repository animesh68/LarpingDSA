class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> map = new HashMap<>();
        int n = bulbs.size();
        for(int i=0;i<n;i++){
            map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0)+1);
        }

        List<Integer> res = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();
            if(value%2 != 0) res.add(key);
        }
        Collections.sort(res);
        return res;
    }
}