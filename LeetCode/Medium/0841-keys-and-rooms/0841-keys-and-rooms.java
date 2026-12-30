class Solution {
    
    List<List<Integer>> rooms;
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        //already given is the adjaceny list
        boolean[] seen = new boolean[rooms.size()];
        this.rooms = rooms;
        seen[0] = true;
        
        dfs(0, seen);

        //now cehck
        for(boolean check : seen){
            if(!check) return false;
        }
        return true;
    }
    void dfs(int currRoom, boolean[] seen){
        //base case
        //if(seen[currRoom]) return;

        seen[currRoom] = true;

        for(int room : rooms.get(currRoom)){
            if(!seen[room]){
                dfs(room, seen);
            }
        }
    }
}