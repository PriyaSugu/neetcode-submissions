class TimeMap {
    class Node<K,V>{
        public K time;
        public V val;

        Node(K time, V val){
            this.time = time;
            this.val = val;
        }
    }

    Map<String, List<Node<Integer, String>>> timeMap;

    public TimeMap() {
        timeMap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        timeMap.computeIfAbsent(key, k -> new ArrayList<>()).add(new Node(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        if(!timeMap.containsKey(key)) return "";
        List<Node<Integer,String>> values = timeMap.get(key);
        int l = 0, r = values.size() - 1;
        String res = "";
        while(l <= r){
            int m = l + (r-l)/2;
            if(values.get(m).time <= timestamp){
                res = values.get(m).val;
                l = m + 1;
            }else if(values.get(m).time > timestamp){
                r = m - 1;
            }
        }
        return res; 
    }
}
