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

 ///// BFS approach
// class Solution {
//     public List<Integer> rightSideView(TreeNode root) {
//         List<Integer> ans=new ArrayList<>();
//         if(root==null) return ans;
//         Queue<TreeNode> q=new LinkedList<>();
//         q.offer(root);
//         while(!q.isEmpty()){
//             int n=q.size();
//             for(int i=0; i<n; i++){
//                 TreeNode curr=q.poll();
//                 if(i==n-1){
//                     ans.add(curr.val);
//                 }
//                 if(curr.left!=null){
//                     q.offer(curr.left);
//                 }
//                 if(curr.right!=null){
//                     q.offer(curr.right);
//                 }
//             }
//         }
//         return ans;
//     }
// }







class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }
        List<Integer> result = new ArrayList<>();
        dfsHelper(result, root, 0);
        return result;
    }
    private void dfsHelper(List<Integer> result, TreeNode root, int depth) {
        if (root == null) {
            return;
        }
        if (depth == result.size()) {
            result.add(root.val);
        }
        dfsHelper(result, root.right, depth + 1);
        dfsHelper(result, root.left, depth + 1);
    }
}