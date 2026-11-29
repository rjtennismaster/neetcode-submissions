class TimeMap {
    private record Entry(int timestamp, String value){}
    private Map<String, List<Entry>> map;

    public TimeMap() {
        map = new HashMap<>();    
    }
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Entry(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        List<Entry> list = map.get(key);
        if (list == null) {
            return "";
        }

        // look for a timestamp <= the given one
        // binary search on the index
        int l = 0;
        int r = list.size() - 1;
        String ans = "";

        while (l <= r) {
            int mid = l + (r - l) / 2;
            Entry e = list.get(mid);
            boolean validTimestamp = e.timestamp() <= timestamp;

            if (validTimestamp) {
                ans = e.value();
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return ans;
    }
}
