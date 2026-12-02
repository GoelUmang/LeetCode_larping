class Solution {
    int[] parent;
    int[] size;

    public String smallestStringWithSwaps( String s, List<List<Integer>> pairs) {
        int n = s.length();
        //better optimisation is using the freq array instead of the priorty queue

        parent = new int[n];
        size = new int[n];

        Arrays.fill(size, 1);

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step1 Union all connected indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Step2 map of root -> min heap
        Map<Integer, PriorityQueue<Character>> hashmap = new HashMap<>();

        // Populate the map
        for(int i = 0; i < n; i++){
            char c = s.charAt(i);
            hashmap.computeIfAbsent(find(i), _ -> new PriorityQueue<>()).add(c);
        }

        // Step 3: Reconstruct the string
        StringBuilder ans = new StringBuilder();

        // for each index find root and append it to ans
        for(int i = 0 ; i < n ; i++){
            ans.append(hashmap.get(find(i)).poll());
        }

        return ans.toString();
    }

    int find(int x) {
        if (parent[x] == x) return x;

        return parent[x] = find(parent[x]);
    }

    void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) return;

        if (size[rootX] < size[rootY]) {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        } else {
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }
    }
}