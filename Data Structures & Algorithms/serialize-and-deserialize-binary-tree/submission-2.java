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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serH(sb, root);
        return sb.toString();
    }

    private void serH(StringBuilder sb, TreeNode node) {
        if (node == null) {
            sb.append("N,");
            return;
        }
        sb.append(node.val).append(",");
        serH(sb, node.left);
        serH(sb, node.right);
    }

    int idx = 0;

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        int[] idx = new int[]{0};
        return desH(arr, idx);        
    }

    private TreeNode desH(String[] arr, int[] idx) {
        if (idx[0] >= arr.length) return null;
        String c = arr[idx[0]++];
        if (c.equals("N")) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(c));
        node.left = desH(arr, idx);
        node.right = desH(arr, idx);
        return node;
    }
}
