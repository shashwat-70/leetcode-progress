/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    StringBuilder sb;
    public String serialize(TreeNode root) {
        sb=new StringBuilder();
        sb.append("[");
        help(root);
        sb.deleteCharAt(sb.length()-1);
        sb.append("]");
        return sb.toString();
    }
    public void help(TreeNode root){
        if(root==null){
            sb.append("null,");
            return;
        }
        sb.append(root.val+",");
        help(root.left);
        help(root.right);
    }

    // Decodes your encoded data to tree.
    TreeNode root;
    int i;
    public TreeNode deserialize(String data) {
        data=data.substring(1,data.length()-1);
        String[] vals=data.split(",");
        i=-1;
        root=helper(vals);
        return root;
    }
    public TreeNode helper(String[] data){
        i++;
        if(i>=data.length || data[i].equals("null")){
            return null;
        }
        TreeNode node=new TreeNode(Integer.parseInt(data[i]));
        node.left=helper(data);
        node.right=helper(data);
        return node;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));