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
    public void flatten(TreeNode root) {
        while(root!=null){
            TreeNode rightest=root.left;
            if(rightest!=null){
                while(rightest.right!=null){
                    rightest=rightest.right;
                }
                rightest.right=root.right;
                root.right=root.left;
                root.left = null;
            }
            root=root.right;
        }
    }
    
}