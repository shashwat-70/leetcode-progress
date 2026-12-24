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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null) return ans;
        Deque<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        boolean flag=true;
        while(!queue.isEmpty()){
            int n=queue.size();
            List<Integer> temp=new ArrayList<>();
            for(int i=0;i<n;i++){
                if(flag){
                    TreeNode rem=queue.removeFirst();
                    if(rem.left!=null)  queue.addLast(rem.left);
                    if(rem.right!=null)  queue.addLast(rem.right);
                    temp.add(rem.val);
                }
                else{
                    TreeNode rem=queue.removeLast();
                    if(rem.right!=null)  queue.addFirst(rem.right);
                    if(rem.left!=null)  queue.addFirst(rem.left);
                    temp.add(rem.val);
                }
            }
            ans.add(temp);
            flag=!flag;
        }
        return ans;
    }
}