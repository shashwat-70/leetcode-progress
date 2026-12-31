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
    int sum=0;
    public int sumNumbers(TreeNode root) {
        if(root==null){
            return sum;
        }
        traverse(root,""+root.val);
        return sum;
    }
    public void traverse(TreeNode root,String s){
        if(root.left==null && root.right==null){
            sum+=Integer.parseInt(s);
            return;
        }
        if(root.left!=null) traverse(root.left,s+root.left.val);
        if(root.right!=null) traverse(root.right,s+root.right.val);
    }
}