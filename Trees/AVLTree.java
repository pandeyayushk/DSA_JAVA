package Trees;

public class AVLTree {
  public class Node {
    private int value;
    private Node left;
    private Node right;
    private int height;

    public Node(int value) {
      this.value = value;
    }

    public int getValue() {
      return value;
    }
  }

  private Node root;

  public AVLTree() {

  }

  public int height(Node node) {
    if (node == null) {
      return -1;
    }
    return node.height;
  }

  public boolean isEmpty() {
    return root == null;
  }

  public void insert(int value) {
    root = insert(value, root);
  }

  private Node insert(int value, Node node) {
    if (node == null) {
      node = new Node(value);
      return node;
    }

    if (value < node.value) {
      node.left = insert(value, node.left);
    }

    if (value > node.value) {
      node.right = insert(value, node.right);
    }

    node.height = Math.max(height(node.left), height(node.right)) + 1;
    return rotate(node);
  }

  private Node rotate(Node node) {

    if (height(node.left) - height(node.right) > 1) {
      //Left heavy
      if (height(node.left.left) - height(node.left.right) > 0){
        //LL case
        return rightRotate(node);
      }
      if (height(node.left.left) - height(node.left.right) < 0) {
        //LR case
        node.left=leftRotate(node.left);
        return rightRotate(node);
      }
    }

    if (height(node.left) - height(node.right) < -1) {
      //Right heavy
      if (height(node.right.right) - height(node.right.left) > 0){
        //RR case
        return leftRotate(node);
      }
      if (height(node.right.right) - height(node.right.left) < 0) {
        //RL case
        node.right=rightRotate(node.right);
        return leftRotate(node);
      }
    }
    return node;
  }
  private Node leftRotate(Node node){
    Node child=node.right;
    node.right=child.left;
    child.left=node;
    node.height=Math.max(height(node.left), height(node.right))+1;
    child.height=Math.max(height(child.left), height(child.right))+1;
    return child;
  }
  private Node rightRotate(Node node){
    Node child=node.left;
    node.left=child.right;
    child.right=node;
    node.height=Math.max(height(node.left), height(node.right))+1;
    child.height=Math.max(height(child.left), height(child.right))+1;
    return child;
  }

  public void delete(int value) {
    root = delete(root, value);
}

  private Node delete(Node node, int value) {
      if (node == null) {
          return null;
      }
      if (value < node.value) {
          node.left = delete(node.left, value);
      }
      else if (value > node.value) {
          node.right = delete(node.right, value);
      }
      else {
          // Case 1 & 2: 0 or 1 child
          if (node.left == null) {
              return node.right;
          }
          if (node.right == null) {
              return node.left;
          }
          // Case 3: 2 children
          Node successor = minimum(node.right);
          node.value = successor.value;
          node.right = delete(node.right, successor.value);
      }
      // Update height
      node.height = Math.max(height(node.left), height(node.right)) + 1;
      // Rebalance
      return rotate(node);
  }
  private Node minimum(Node node) {
    while (node.left != null) {
        node = node.left;
    }
    return node;
  }

  public void populate(int[] nums) {
    for (int i = 0; i < nums.length; i++) {
      this.insert(nums[i]);
    }
  }

  public void populatedSorted(int[] nums) {
    populatedSorted(nums, 0, nums.length);
  }

  private void populatedSorted(int[] nums, int start, int end) {
    if (start >= end) {
      return;
    }

    int mid = (start + end) / 2;

    this.insert(nums[mid]);
    populatedSorted(nums, start, mid);
    populatedSorted(nums, mid + 1, end);
  }

  public boolean balanced() {
    return balanced(root);
  }

  private boolean balanced(Node node) {
    if (node == null) {
      return true;
    }
    return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);
  }

  public void display() {
    display(this.root, "Root Node: ");
  }

  private void display(Node node, String details) {
    if (node == null) {
      return;
    }
    System.out.println(details + node.value);
    display(node.left, "Left child of " + node.value + " : ");
    display(node.right, "Right child of " + node.value + " : ");
  }
  public static void main(String[] args) {
    AVLTree tree=new AVLTree();
    for(int i=0;i<8;i++){
      tree.insert(i);
    }
    for(int i=12;i>7;i--){
      tree.insert(i);
    }
    tree.display();
    System.out.println(tree.balanced());
  }

}