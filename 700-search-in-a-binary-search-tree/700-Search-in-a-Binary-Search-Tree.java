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
    public TreeNode searchBST(TreeNode root, int val) {
        // TreeNode curr=root;
        // while(curr!=null){
        //     if(curr.val==val){
        //         return curr;
        //     }
        //     else if(curr.val>val){
        //         curr=curr.left;
        //     }
        //     else{
        //         curr=curr.right;
        //     }
        // }
        // return null;

        return searchBinaryTree(root, val);
    }

    public TreeNode searchBinaryTree(TreeNode node, int val){
        if(node==null){
            return null;
        }
        if(node.val==val){
            return node;
        }
        if(node.val>val){
            return searchBinaryTree(node.left, val);
        }
        return searchBinaryTree(node.right, val);
    }
}