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
    int count;
    public int kthSmallest(TreeNode root, int k) {
        if(root==null){
            return -1;
        }

        int L=kthSmallest(root.left,k);
        if(L!=-1)   return L;

        count++;
        if(count==k)    return root.val;

        int R=kthSmallest(root.right,k);
        return R;
    }
}