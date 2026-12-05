class HitCounter {
    Deque<Integer> deque;
    public HitCounter() {
        //Initializes the object of the hit counter system.
        deque = new ArrayDeque<>();
    }
    
    public void hit(int timestamp) {
        //Records a hit that happened at timestamp (in seconds).
        //main stuff

        while( !deque.isEmpty() &&timestamp - deque.getFirst() >= 300){
            deque.removeFirst();
        }
        deque.offer(timestamp);
    }
    
    public int getHits(int timestamp) {
        // Returns the number of hits in the past 5 minutes from timestamp\
        hit(timestamp);
        deque.remove(timestamp);
        return deque.size();
    }
}

/**
 * Your HitCounter object will be instantiated and called as such:
 * HitCounter obj = new HitCounter();
 * obj.hit(timestamp);
 * int param_2 = obj.getHits(timestamp);
 */