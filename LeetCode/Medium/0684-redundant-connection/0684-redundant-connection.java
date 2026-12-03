class Solution {
    int[] parent;
    int[] size;
    public int[] findRedundantConnection(int[][] edges) {
        //if u find they belong to the same union thats the ans
        int n = edges.length;

        parent = new int[n+1];
        for(int i = 0 ; i <= n ; i++) parent[i] = i;

        int[] ans = new int[2];

        size = new int[n+1];
        Arrays.fill(size, 1);

        //union fn return false means that pair is the ans;
        for(int[] edge : edges){
            if(!union(edge[0],edge[1])){
                ans[0] = edge[0];
                ans[1] = edge[1];
                return ans;
            }
        }
        return new int[]{-1,-1};
    }

    int find(int x){
        if(parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    boolean union(int x, int y){
        int rootX = find(x);
        int rootY = find(y);

        if(rootX == rootY) return false;

        if(size[rootX] <= size[rootY]){
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        }else{
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }

        return true;
    }
}