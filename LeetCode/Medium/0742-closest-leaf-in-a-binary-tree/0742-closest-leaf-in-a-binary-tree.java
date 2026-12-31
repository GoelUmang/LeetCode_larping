/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    Map<TreeNode, List<TreeNode>> graph = new HashMap<>();
    TreeNode target;
    int k;

    public int findClosestLeaf(TreeNode root, int k) {
        //converting this tree to graph
        this.k = k;

        buildGraph(root, null);

        //now the graph is converted so bfs
        Queue<TreeNode> queue = new ArrayDeque<>();
        Set<TreeNode> seen = new HashSet<>();

        queue.offer(target);
        seen.add(target);

        while (!queue.isEmpty()) {

            TreeNode curr = queue.poll();

            // First leaf encountered is a nearest leaf
            if (curr.left == null && curr.right == null) {
                return curr.val;
            }

            // Explore all neighbors
            for (TreeNode neighbor : graph.get(curr)) {
                if (!seen.contains(neighbor)) {
                    seen.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }

        return -1;
    }
    //
    void buildGraph(TreeNode curr, TreeNode parent) {
        // Base case
        if (curr == null) return;

        // Initialize adjacency list
        graph.putIfAbsent(curr, new ArrayList<>());

        // Find target node
        if (curr.val == k) {
            target = curr;
        }

        // Add bidirectional connection
        if (parent != null) {
            graph.get(curr).add(parent);
            graph.get(parent).add(curr);
        }

        // Explore both subtrees
        buildGraph(curr.left, curr);
        buildGraph(curr.right, curr);
    }
}