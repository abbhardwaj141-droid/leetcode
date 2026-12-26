class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < bulbs.size(); i++) {
            map.put(bulbs.get(i), map.getOrDefault(bulbs.get(i), 0) + 1);
        }
        bulbs.clear();
        for(int key : map.keySet()) {
            if(map.get(key) % 2 == 1) {
                bulbs.add(key);
            }
        }
        Collections.sort(bulbs);
        return bulbs;
    }
}