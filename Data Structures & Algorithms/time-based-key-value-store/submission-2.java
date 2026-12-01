class TimeMap {

    public Map<String, List<Pair<String, Integer>>> storeMap;

    public TimeMap() {
        storeMap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Pair<String,Integer>> tempList;
        if(storeMap.get(key) != null) {
            tempList = storeMap.get(key);
        } else {
            tempList = new ArrayList<>();
        }

        Pair<String, Integer> tempPair = new Pair<>(value, timestamp);
        tempList.add(tempPair);

        storeMap.put(key, tempList);
    }
    
    public String get(String key, int timestamp) {
        
        List<Pair<String, Integer>> tempList;
        if(storeMap.get(key) != null) {
            tempList = storeMap.get(key);
        } else {
            return "";
        }

        //we binary search here, because we know ALL the timestamps are stricly increasing
        int l = 0;
        int r = tempList.size()-1;

        while(l <= r) {
            int m = l + (r-l)/2;

            if(tempList.get(m).getValue() > timestamp) {
                r = m - 1;
            } else {
                l = m + 1;
            }
        }

        return l == 0 ? "":tempList.get(l-1).getKey();
    } 
}
