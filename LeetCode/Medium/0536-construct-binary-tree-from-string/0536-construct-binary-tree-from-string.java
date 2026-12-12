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
    int i;

    public TreeNode str2tree(String s) {
        /*
            Constraints: 
            length of s
            will it be a proper valid bnary tree
            Idea: recursion
            start from root and dig deeper for the left 
            pre order transversal

        */
        i = 0;
        return buildTree(s);
    }

    public TreeNode buildTree(String s){
        //base case : if we reahced at the end
        if(i >= s.length()){
            return null;
        }

        int sign = 1;
        int val = 0;
        if(s.charAt(i) == '-'){
            sign = -1;
            i++;
        }

        while( i < s.length() && Character.isDigit(s.charAt(i))){
            val = val * 10 + (s.charAt(i++) - '0');
        }

        //now we have the value of the node numerica
        TreeNode node = new TreeNode(sign * val);

        //explore the left 
        //if ( then left child exxiets 
        if(i < s.length() && s.charAt(i) == '('){
            i++;//to get to left child
            node.left = buildTree(s);
            i++;
        }

        //explore the right
        if(i < s.length() && s.charAt(i) =='('){
            i++;
            node.right = buildTree(s);
            i++;
        }
        //return the root
        return node;
    }
    
}