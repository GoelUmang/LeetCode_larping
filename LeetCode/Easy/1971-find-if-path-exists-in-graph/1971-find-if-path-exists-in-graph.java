class Solution {
    //boolean[] seen;
    int[] parent;
    int[] size;
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        //union find approach
        parent = new int[n];
        size = new int[n];
        Arrays.fill(size, 1);
        for(int i = 0 ; i < n ; i++){
            parent[i] = i;
        }
        //now add connections
        for(int[] edge : edges ){
            int rootX = find(edge[0]);
            int rootY = find(edge[1]);

            union(rootX, rootY);

        }
        return find(source) == find(destination);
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

        if(size[rootX] < size[rootY]){
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        } else {
        parent[rootY] = rootX;
        size[rootX] += size[rootY];
    }
    }
}


        //dfs approach
        // seen = new boolean[n];
        // Map<Integer, List<Integer>> graph = new HashMap<>();

        // for(int[] edge : edges){
        //     int a = edge[0], b = edge[1];
        //     graph.computeIfAbsent(a, val -> new ArrayList<>()).add(b);
        //     graph.computeIfAbsent(b, val -> new ArrayList<>()).add(a);
        // }
        // return dfs(graph, source, destination);
    //}

    // public boolean dfs(Map<Integer, List<Integer>> graph ,int curr, int destination){
    //     if(curr == destination) return true;

    //     seen[curr] = true;

    //     for(int next : graph.get(curr)){
    //         if(!seen[next]){
    //             if(dfs(graph,next, destination)) return true;
    //         }
    //     }
    //     return false;
    // }

//}