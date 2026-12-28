class TimeMap {

    HashMap<String, List<Pair<String, Integer>>> map = new HashMap<>();

    public TimeMap() {
        
    }
    
    public void set(String key, String value, int timestamp) {
        
        map.putIfAbsent(key, new ArrayList<>());
        Pair<String, Integer> pair = new Pair(value,timestamp);
        map.get(key).add(pair);
    }
    
    public String get(String key, int timestamp) {

        if(!map.containsKey(key)) {
            return "";
        }
        
        List<Pair<String, Integer>> list = map.get(key);
        int l = 0, r = list.size();
        String value = "";
        while ( l < r) {
            int mid = l + (r-l)/2;
            if (list.get(mid).getValue() <= timestamp) {
                value = list.get(mid).getKey();
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        return value;
        
    }
}
