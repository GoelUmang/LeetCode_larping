class Solution {
    int[] parent;
    int numOfConnectedComponents;
    public int makeConnected(int n, int[][] connections) {
        int len = connections.length;
        if(n - 1 > len) return -1;

        parent = new int[n];
        numOfConnectedComponents = 0;

        for(int i = 0; i < n; i++){
            parent[i] = i;
        }

        //find the no of isolated computers
        for(int[] connection : connections){
            union(connection[0], connection[1]);
        }
        return n - numOfConnectedComponents - 1;
    }
    int find(int x){
        if(parent[x] == x){
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    void union(int x, int y){
        int rootX = find(x);
        int rootY = find(y);

        if(rootX != rootY){
            parent[rootX] = rootY;
            numOfConnectedComponents++;
        }
    }
}