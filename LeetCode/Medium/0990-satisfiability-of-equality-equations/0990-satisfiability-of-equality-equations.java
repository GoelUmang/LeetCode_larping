class Solution {
    int[] parent;
    int[] size;

    public boolean equationsPossible(String[] equations) {
        //solving using the union find
        int n = equations.length;
        parent = new int[26];
        size = new int[26];
        for(int i = 0; i < 26; i++){
            parent[i] = i;
            size[i] = 1;
        }
        for(String str : equations){
            char x = str.charAt(0);
            char y = str.charAt(3);
            int rootX = x - 'a';
            int rootY = y - 'a';
            char marker = str.charAt(1);

            

            //they belong to the same group dpends on the marker
            if(marker == '='){
                union(rootX, rootY);
            }
        }

        for(String str : equations){
            char x = str.charAt(0);
            char y = str.charAt(3);
            int rootX = x - 'a';
            int rootY = y - 'a';
            char marker = str.charAt(1);

            

            //they belong to the same group dpends on the marker
            if(marker != '=' && find(rootY) == find(rootX)){
                return false ;
            }
        }
        return true;
    }

    int find(int x){
        if(parent[x] == x)return x;
        return parent[x] = find(parent[x]);
    }

    boolean union(int x, int y){
        int rootX = find(x);
        int rootY = find(y);

        if(rootX == rootY) return true;

        if(size[rootX] < size[rootY]){
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        }else{
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }
        return false;
    }

}