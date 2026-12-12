class MyHashSet {

    ArrayList<Integer> arr;
    public MyHashSet() {
        arr = new ArrayList<>(1000000);

        for(int i = 0; i <= 1000000; i++){
            arr.add(0);
        }
    }
    
    public void add(int key) {
    
            arr.set(key, key+1);
        
    }
    
    public void remove(int key) {

        if(arr.get(key) == key+1){
            arr.set(key, 0);
        }
        
    }
    
    public boolean contains(int key) {
        if(arr.get(key) != 0){
            return true;
        }
        return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */