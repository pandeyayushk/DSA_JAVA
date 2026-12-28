package Trees;


public class SerializeAndDeserialize {
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        //The reason to store null is to correctly know which part is right and left subtree
        //Without it we can't fully construct a tree with just one dfs traversal stored
        if (root == null)
            return "null";
        return root.val + "," + serialize(root.left) + "," + serialize(root.right);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        //We can't directly use int idx as it won't be reflected back in the caller
        int[] idx = { 0 };
        String[] nodes = data.split(",");
        return deserialize(nodes, idx);
    }

    private TreeNode deserialize(String[] nodes, int[] idx) {
        if (nodes[idx[0]].equals("null")) {
            idx[0]++;
            return null;
        }
        TreeNode root = new TreeNode(Integer.parseInt(nodes[idx[0]]));
        idx[0]++;
        root.left = deserialize(nodes, idx);
        root.right = deserialize(nodes, idx);
        return root;
    }
}
