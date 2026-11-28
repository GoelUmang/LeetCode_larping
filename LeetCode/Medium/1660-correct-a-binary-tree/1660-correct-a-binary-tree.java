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
    public TreeNode correctBinaryTree(TreeNode root) {
        //one invalid node, where RIGHT child incorrectly points to another node at the same depth
        //if node.right points to two nodes we know its incorrect and remove 
        
        Queue<TreeNode[]> queue = new LinkedList<>();

        //add the root
        queue.offer(new TreeNode[]{root, null});

        while(!queue.isEmpty()){
            int currSize = queue.size();
            Set<TreeNode> set = new HashSet<>();

            //as defection is only from right , we put right first then left
            //so 
            for(int i = 0; i < currSize; i++){
                TreeNode[] temp = queue.poll();
                
                TreeNode currNode = temp[0];
                TreeNode parent = temp[1];

                //if set alredy has the the val. its the defective one
                if(set.contains(currNode.right)){
                    //now deletion
                    if(parent.left == currNode){
                        parent.left = null;
                    }else parent.right = null;
                    //only one defective return early
                    return root;
                }
                //if not add to the set
                set.add(currNode);

                //if node has child, pussy it 
                if(currNode.right != null){
                    queue.add(new TreeNode[]{currNode.right, currNode});
                }
                if(currNode.left != null){
                    queue.add(new TreeNode[]{currNode.left, currNode});
                }
            }
        }
        return null;
    }
}