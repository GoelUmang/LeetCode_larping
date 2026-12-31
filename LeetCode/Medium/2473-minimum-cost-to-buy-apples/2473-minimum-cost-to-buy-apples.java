class Solution {
    public long[] minCost(int n, int[][] roads, int[] appleCost, int k) {
        //Dijkstra's Algo
        //   - multi source

        //step 1 : builidng the graph
        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Making undirected graph
        for (int[] road : roads) {
            int to = road[0] - 1;
            int from = road[1] - 1;
            int cost = road[2];

            graph.get(from).add(new int[]{to, cost});
            graph.get(to).add(new int[]{from, cost});
        }

        //Step2: Create the priority queue
        long[] ans = new long[n];

        PriorityQueue<long[]> queue = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        // Every city is a starting point
        for (int i = 0; i < n; i++) {
            ans[i] = appleCost[i];
            queue.offer(new long[]{i, ans[i]});
        }

        // Multi-source Dijkstra
        while (!queue.isEmpty()) {
            long[] node = queue.poll();

            int curr = (int) node[0];
            long currCost = node[1];

            // Skip outdated entries
            if (currCost > ans[curr]) {
                continue;
            }

            for (int[] neighbor : graph.get(curr)) {
                int next = neighbor[0];
                int cost = neighbor[1];

                long newCost = currCost + (long) cost * (k + 1L);

                // Found a cheaper way to buy an apple
                if (newCost < ans[next]) {
                    ans[next] = newCost;

                    queue.offer(new long[]{next, newCost});
                }
            }
        }

        return ans;

    }
}