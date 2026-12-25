package Trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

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

class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {
    }

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
}

public class BFS {
    public List<List<Integer>> levelOrder(TreeNode root) {
        // Add first element in Queue
        // Then run a loop for queue not empty
        // inside run another loop for queue size
        // add children and then pop the element
        if (root == null)
            return new ArrayList<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        List<List<Integer>> ans = new ArrayList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode popped = queue.poll();
                if (popped.left != null) {
                    queue.offer(popped.left);
                }
                if (popped.right != null) {
                    queue.offer(popped.right);
                }
                level.add(popped.val);
            }
            ans.add(level);
        }
        return ans;
    }

    // Leetcode average of level sum
    public List<Double> averageOfLevels(TreeNode root) {
        if (root == null)
            return new ArrayList<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        List<Double> ans = new ArrayList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            Double levelSum = 0.0;
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode popped = queue.poll();
                if (popped.left != null) {
                    queue.offer(popped.left);
                }
                if (popped.right != null) {
                    queue.offer(popped.right);
                }
                levelSum += popped.val;
            }
            ans.add(levelSum / size);
        }
        return ans;
    }

    public TreeNode findSuccessor(TreeNode root, int key) {
        if (root == null)
            return null;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode popped = queue.poll();
                if (popped.left != null) {
                    queue.offer(popped.left);
                }
                if (popped.right != null) {
                    queue.offer(popped.right);
                }
                if (popped.val == key) {
                    return queue.peek();
                }
            }
        }
        return null;
    }

    // Zig Zag traversal
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        // Implement a BFS traversal first
        // Maitain a boolean to reverse the result each level starting from false
        // When true reverse the level array list
        // After each level flip the boolean
        // To avoid reversing use deque
        // When not reversed add at back and remove front
        // When reversed add at front and remove back. Also add right child first then
        // left
        if (root == null)
            return new ArrayList<>();
        Deque<TreeNode> queue = new ArrayDeque<>();
        List<List<Integer>> ans = new ArrayList<>();
        queue.offer(root);
        boolean reversed = false;
        while (!queue.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                if (reversed) {
                    TreeNode popped = queue.pollLast();
                    if (popped.right != null) {
                        queue.offerFirst(popped.right);
                    }
                    if (popped.left != null) {
                        queue.offerFirst(popped.left);
                    }
                    level.add(popped.val);
                } else {
                    TreeNode popped = queue.pollFirst();
                    if (popped.left != null) {
                        queue.offerLast(popped.left);
                    }
                    if (popped.right != null) {
                        queue.offerLast(popped.right);
                    }
                    level.add(popped.val);
                }
            }
            reversed = !reversed;
            ans.add(level);
        }
        return ans;
    }

    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        if (root == null)
            return new ArrayList<>();

        // Find a way to go form bottom to up in the stack
        // We have to go on with normal bfs
        // Reverse the final prepared ans list
        // For more optimal approach add each level at index zero

        Queue<TreeNode> queue = new ArrayDeque<>();
        List<List<Integer>> ans = new ArrayList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode popped = queue.poll();
                if (popped.left != null) {
                    queue.offer(popped.left);
                }
                if (popped.right != null) {
                    queue.offer(popped.right);
                }
                level.add(popped.val);
            }
            ans.add(0, level);
        }
        return ans;
    }

    public Node connect(Node root) {
        if (root == null)
            return null;
        // Root node next pointer will always be null
        // Start with taking a null right node at everylevel
        // then store the current node as right node
        // add the right child in the queue first
        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            Node rightNode = null;
            for (int i = 0; i < size; i++) {
                Node popped = queue.poll();
                if (popped.right != null) {
                    queue.offer(popped.right);
                }
                if (popped.left != null) {
                    queue.offer(popped.left);
                }
                popped.next = rightNode;
                rightNode = popped;
            }
        }
        return root;
    }

    public Node connectOptimal(Node root) {
        if (root == null)
            return null;
        Node leftMost = root;
        while (leftMost.left != null) {
            Node current = leftMost;
            while (current != null) {
                current.left.next = current.right;
                if (current.next != null) {
                    current.right.next = current.next.left;
                }
                current = current.next;
            }
            leftMost = leftMost.left;
        }
        return root;
    }

    public List<Integer> rightSideView(TreeNode root) {
        if (root == null)
            return new ArrayList<>();
        // Perform bfs
        // Add only the first element of the level in the ans
        Queue<TreeNode> queue = new ArrayDeque<>();
        List<Integer> ans = new ArrayList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode popped = queue.poll();
                if (popped.right != null) {
                    queue.offer(popped.right);
                }
                if (popped.left != null) {
                    queue.offer(popped.left);
                }
                if (i == 0) {
                    ans.add(popped.val);
                }
            }
        }
        return ans;
    }

    public boolean isCousinsBruteForce(TreeNode root, int x, int y) {
        if (root == null)
            return false;

        // Perform bfs algo and find the values in a level

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            int found = 0;
            for (int i = 0; i < size; i++) {
                TreeNode popped = queue.poll();
                if (popped.left != null && popped.right != null) {
                    if (popped.left.val == x && popped.right.val == y)
                        return false;
                    if (popped.left.val == y && popped.right.val == x)
                        return false;
                }
                if (popped.left != null) {
                    queue.offer(popped.left);
                }
                if (popped.right != null) {
                    queue.offer(popped.right);
                }
                if (popped.val == x) {
                    found++;
                }
                if (popped.val == y) {
                    found++;
                }
                System.out.println(i + " time:" + popped.val + "val" + found);
                if (found == 2)
                    return true;
            }
        }
        return false;

    }

    public boolean isCousinsOptimal(TreeNode root, int x, int y) {
        TreeNode xx = findNode(root, x);
        TreeNode yy = findNode(root, y);

        return (level(root, xx, 0) == level(root, yy, 0) && !isSibling(root, xx, yy));

    }

    private TreeNode findNode(TreeNode root, int x) {
        if (root == null)
            return null;
        if (root.val == x)
            return root;
        TreeNode n = findNode(root.left, x);
        if (n != null)
            return n;
        return findNode(root.right, x);
    }

    private int level(TreeNode root, TreeNode target, int level) {
        if (root == null)
            return 0;
        if (root == target)
            return level;
        int l = level(root.left, target, level + 1);
        if (l != 0)
            return l;
        return level(root.right, target, level + 1);
    }

    private boolean isSibling(TreeNode root, TreeNode x, TreeNode y) {
        if (root == null)
            return false;

        return ((root.left == x && root.right == y) || (root.left == y && root.right == x)
                || isSibling(root.left, x, y) || isSibling(root.right, x, y));
    }

    public boolean isSymmetric(TreeNode root) {
        // Add in the queue in the order left.left then right.right then left.right and
        // then
        // right.left
        // Use linkedlist queue to support null entry(ArrayDeque does not support null
        // entries)
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root.left);
        queue.offer(root.right);
        while (!queue.isEmpty()) {
            TreeNode Left = queue.poll();
            TreeNode Right = queue.poll();
            if (Left == null && Right == null) {
                continue;
            }
            if (Left == null || Right == null) {
                return false;
            }
            if (Left.val != Right.val) {
                return false;
            }
            queue.offer(Left.left);
            queue.offer(Right.right);
            queue.offer(Left.right);
            queue.offer(Right.left);
        }
        return true;
    }
}
