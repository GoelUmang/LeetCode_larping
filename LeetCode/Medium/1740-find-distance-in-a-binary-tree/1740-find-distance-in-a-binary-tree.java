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
    int ans = 0;
    public int findDistance(TreeNode root, int p, int q) {
        //kind of same as the LCA, if we can find the parent pointer and then can fidn the distance from
        //the parent to p and parent to q and then add
        if(p == q) return 0;
        dfs(root, p , q);
        return ans;
    }

     // 0 No unresolved target in this subtree
    // 1 curr node is a target
    // k: Target is k edges away from the current parent
    public int dfs(TreeNode root, int p, int q){
        if(root == null){
            //base case: null cant hold the target
            return 0;
        }

        //post order
        int distLeft =  dfs(root.left, p, q);
        int distRight = dfs(root.right, p, q);

        //is root the p or q
        boolean target = (root.val == p || root.val == q);
        
        //Case 1: Both targets found (current node is LCA)
        //p and q are no in one subtree
        if ((distLeft > 0 && distRight > 0) ||
            //this tells that we are at the lca and our node ie either 
            //p or q which is either the left is 0 or the right is 0
            //hense the ans = dist of left + right
            (target && (distLeft > 0 || distRight > 0))) {
            ans = distLeft + distRight;
            return 0;
        }

        // Case 2: Only one target found
        //and return the distance to the parent call
        // and + 1 for the curr to parent edfe
        if (target || distLeft > 0 || distRight > 0)
            return Math.max(distLeft, distRight) + 1;


        return 0;
    }
}