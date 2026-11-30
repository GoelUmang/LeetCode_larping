class Solution {
    int[] parent;
    int[] size;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        //first dsu
        parent = new int[n];
        size = new int[n];

        boolean[] ans = new boolean[requests.length];

        for(int i = 0; i < n ; i++){
            parent[i] = i;
            size[i] = 1;
        }

        for(int i = 0; i < requests.length; i++){
            int rootU = find(requests[i][0]);
            int rootV = find(requests[i][1]);

            //alredy connectred
            if(rootU == rootV){
                ans[i] = true;
                continue;
            }

            boolean flag = true;

            //check if merge is in restriction

            for(int[] restriction : restrictions){
                int rootA = find(restriction[0]);
                int rootB = find(restriction[1]);

                if((rootA == rootU && rootB == rootV) ||
                    rootA == rootV && rootB == rootU
                ){
                    flag = false;
                    break;//cant happen make flase
                }
            }

            //mergeing when no restriciton
            if(flag){
                union(rootU, rootV);
            }

            ans[i] = flag;
            
        }
        return ans;
    }

    public int find(int x){
        if(parent[x] == x){
            return x;
        }
        return parent[x] = find(parent[x]);//update the parent
    }

    void union (int x, int y){
        int rootx = find(x);
        int rooty = find(y);

        if (rootx == rooty) return;

        if (size[rootx] < size[rooty]) {
            parent[rootx] = rooty;
            size[rooty] += size[rootx];
        }   else {
            parent[rooty] = rootx;
            size[rootx] += size[rooty];
        }
    }
}