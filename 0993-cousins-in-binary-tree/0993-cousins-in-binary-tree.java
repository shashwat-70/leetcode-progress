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
    public boolean isCousins(TreeNode root, int x, int y) {
        int X=height(root,x,0);
        int Y=height(root,y,0);
        if(X!=Y){
            return false;
        }
        return !isSiblings(root,x,y);
    }
    public static int height(TreeNode node,int val,int h){
        if(node==null){
            return -1;
        }
        if(node.val==val){
            return h;
        }
        int left=height(node.left,val,h+1);
        int right=height(node.right,val,h+1);
        if(left!=-1){
            return left;
        }
        if(right!=-1){
            return right;
        }
        return -1;
    }
    public static boolean isSiblings(TreeNode root,int a,int b){
        if(root==null){
            return false;
        }
        if(root.left!=null && root.right!=null){
            if((root.left.val==a && root.right.val==b) || (root.left.val==b && root.right.val==a)){
                return true;
            }
        }
        return isSiblings(root.left,a,b) || isSiblings(root.right,a,b);
    }
}