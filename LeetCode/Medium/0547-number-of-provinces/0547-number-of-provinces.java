class Solution {
    int[][] isConnected;
    boolean[] connections;

    public int findCircleNum(int[][] isConnected) {
        this.isConnected = isConnected;
        int connectedComponents = 0;
        int n = isConnected.length;
        connections = new boolean[n];
        
        for(int row = 0 ; row < n ; row++){
                if(!connections[row]){
                    connectedComponents++;
                    dfs(row);
                }
        }
        return connectedComponents;
    }
    void dfs(int currCity){
        //we mark the currCity as seen/connected
        connections[currCity] = true;
        
        for(int col = 0; col < isConnected.length ; col++){
            //is the city has
            if(!connections[col] && isConnected[currCity][col] == 1){
                dfs(col);
            }
        }
    }
}
// class Solution {
//     int[] parent;
//     int[] size;
    
//     public int findCircleNum(int[][] isConnected) {
//         //union find approach
//         int n = isConnected.length;
//         int province = n;

//         parent = new int[n];
//         for(int i = 0; i < n ;i++)parent[i] = i;

//         size = new int[n];
//         Arrays.fill(size, 1);

//         for(int i = 0; i < n; i++){
//             for(int j = i+1; j < isConnected[i].length ;j++){
//                 if(isConnected[i][j] == 1 && union(i,j)){
//                     province--;
//                 }
//             }
//         }
//         return province;
//     }

//     public int find(int x){
//         if(parent[x] == x) return x;
//         return parent[x] = find(parent[x]);
//     }

//     boolean union(int x, int y){
//         int rootX = find(x);
//         int rootY = find(y);

//         if(rootX == rootY) return false;

//         if(size[rootX] <= size[rootY]){
//             parent[rootX] = rootY;
//             size[rootY] += size[rootX];
//         }else{
//             parent[rootY] = rootX;
//             size[rootX] += size[rootY];
//         }
//         return true;
//     }
// }
// //         if(isConnected.length == 1) return 1;
// //         int n = isConnected.length; //as its an n x n matrix we dont need another for col
// //         boolean[] seen = new boolean[n];

// //         int province = 0;

// //         for(int row = 0; row < n; row++){
// //             if(!seen[row]){
// //                 province++;
// //                 dfs(seen, isConnected, row);
// //             }
// //         }
// //         return province;
// //     }

// //     public void dfs(boolean[] seen, int[][] isConnected , int currCity){
// //         //we mark the currCity as seen/connected
// //         for(int col = 0; col < isConnected.length ; col++){
// //             //is the city has
// //             if(!seen[col] && isConnected[currCity][col] == 1){
// //                 seen[col] = true;
// //                 dfs(seen, isConnected, col);
// //             }
// //         }
// //     }
// // }