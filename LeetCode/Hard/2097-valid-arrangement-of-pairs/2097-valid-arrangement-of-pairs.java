class Solution {
    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        //so we have to arrange in such a way that
        //end[i-1] == start[i]

        //Step1 create an adjacency list

        //one start can have multiple end values
        Map<Integer, Integer> degree = new HashMap<>();

        for(int[] pair : pairs){
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            //store outdegree - indegree
            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        //Step2 find the starting node
        //if all nodes are balanced we can start from any node
        int start = pairs[0][0];

        for(int node : degree.keySet()){
            if(degree.get(node) == 1){
                start = node;
                break;
            }
        }

        //Step3 perform dfs
        //we have to visit every edge exactly once
        dfs(start);

        //Step4 reverse the path
        //since we added nodes while returning from dfs
        Collections.reverse(path);

        //Step5 convert the path into pairs
        int[][] ans = new int[pairs.length][2];

        for(int i = 0; i < pairs.length; i++){
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    private void dfs(int node){
        //while the current node has outgoing edges
        while(graph.containsKey(node) && !graph.get(node).isEmpty()){
            //remove the edge so we dont visit it again
            int next = graph.get(node).pollFirst();

            dfs(next);
        }

        //add the node only when all its edges are exhausted
        path.add(node);
    }
}