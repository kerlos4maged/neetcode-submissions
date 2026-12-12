class TimeMap {
    private final Map<String, TreeMap<Integer, String>> keyList;

    public TimeMap() {
        this.keyList = new TreeMap<>();
    }

    public void set(String key, String value, int timestamp) {
        this.keyList.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        if (!this.keyList.containsKey(key)) return "";
        TreeMap<Integer, String> timestamps = this.keyList.get(key);
        Map.Entry<Integer, String> entry = timestamps.floorEntry(timestamp);
        return entry == null ? "" : entry.getValue();
    }
}