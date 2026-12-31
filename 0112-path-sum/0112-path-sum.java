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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root==null){
            return false;
        }
        return help(root,targetSum-root.val);
    }
    public boolean help(TreeNode root, int targetSum) {
        if(root.left==null && root.right==null && targetSum==0){
            return true;
        }
        boolean left=false;
        boolean right=false;
        if(root.left!=null) left=help(root.left,targetSum-root.left.val);
        if(root.right!=null) right=help(root.right,targetSum-root.right.val);
        return left||right;
    }
}