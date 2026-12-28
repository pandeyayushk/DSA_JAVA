package Trees;

import java.util.Arrays;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class DFS {
    // Use dfs (in order)
    // Calculate height of the tree and add left and right height
    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }

    private int height(TreeNode root) {
        if (root == null)
            return 0;
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        int dia = leftHeight + rightHeight;
        diameter = Math.max(dia, diameter);
        return Math.max(leftHeight, rightHeight) + 1;
    }

    public TreeNode invertTree(TreeNode root) {
        // Swap Left child then right child then the node
        // That is basic postorder
        if (root == null)
            return null;
        invertTree(root.left);
        invertTree(root.right);
        swap(root);
        return root;
    }

    private void swap(TreeNode root) {
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
    }

    public int maxDepth(TreeNode root) {
        if (root == null)
            return 0;
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        int depth = Math.max(left, right) + 1;
        return depth;
    }

    // Making node using middle elements
    // Left side of array will always be smaller
    // Right side of array will always be bigger
    public TreeNode sortedArrayToBST(int[] nums) {
        TreeNode root = insertSortedArray(nums, 0, nums.length - 1);
        return root;
    }

    private TreeNode insertSortedArray(int[] nums, int start, int end) {
        if (start > end)
            return null;
        int mid = start + (end - start) / 2;
        TreeNode node = new TreeNode(nums[mid]);
        node.left = insertSortedArray(nums, start, mid - 1);
        node.right = insertSortedArray(nums, mid + 1, end);
        return node;
    }

    public boolean isValidBST(TreeNode root) {
        // Traverse in preorder dfs
        // For everylevel maintain the range in which the node value should lie in
        // Update low with node value while going right
        // Update high with node value while going left
        return compare(root, null, null);
    }

    private boolean compare(TreeNode root, Integer low, Integer high) {
        if (root == null)
            return true;
        if (low != null && root.val <= low)
            return false;
        if (high != null && root.val >= high)
            return false;
        boolean Left = compare(root.left, low, root.val);
        boolean Right = compare(root.right, root.val, high);
        return Left && Right;
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        //Start searching from top
        //if node equls to one of the required one return the node
        //Recurse for left and right subtree of node
        //If both are not null that means the current node is ans
        //If either is null that means the node not found is in a subtree of the node which 
        //is found so just return the not null value
        if (root == null)
            return null;
        if (root == p || root == q)
            return root;
        TreeNode Left = lowestCommonAncestor(root.left, p, q);
        TreeNode Right = lowestCommonAncestor(root.right, p, q);
        if (Left != null && Right != null)
            return root;
        return (Left != null) ? Left : Right;
    }

    int count = 0;
    public int kthSmallest(TreeNode root, int k) {
        //This is basically In order travesal
        //It give the sorted array and then take the kth element in that
        TreeNode ans = getNode(root, k);
        return ans.val;
    }

    private TreeNode getNode(TreeNode root, int k) {
        if (root == null)
            return null;
        TreeNode Left = getNode(root.left, k);
        if (Left != null)
            return Left;
        count++;
        if (k == count)
            return root;
        return getNode(root.right, k);
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder.length == 0) {
            return null;
        }
        int r = preorder[0];
        int idx = 0;
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i] == r) {
                idx = i;
                break;
            }
        }

        TreeNode root = new TreeNode(r);
        root.left = buildTree(Arrays.copyOfRange(preorder, 1, idx + 1), Arrays.copyOfRange(inorder, 0, idx));
        root.right = buildTree(Arrays.copyOfRange(preorder, idx + 1, preorder.length),
                Arrays.copyOfRange(inorder, idx + 1, inorder.length));
        return root;
    }
}
