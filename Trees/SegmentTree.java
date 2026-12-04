package Trees;


public class SegmentTree {
    public class Node {
    private int data;
    private Node left;
    private Node right;
    private int start;
    private int end;

    public Node(int start,int end) {
      this.start=start;
      this.end=end;
    }
  }
  private Node root;

  public SegmentTree(int[] arr) {
    this.root=constructTree(arr,0,arr.length-1);
  }
  private Node constructTree(int[] arr,int start,int end){
    if(start==end){
        Node leaf=new Node(start, end);
        leaf.data=arr[start];
        return leaf;
    }
    Node node=new Node(start, end);
    int mid=(start+end)/2;
    node.left=this.constructTree(arr, start, mid);
    node.right=this.constructTree(arr, mid+1, end);
    node.data=node.left.data+node.right.data;
    return node;
  }
  public int query(int qsi,int qei){
    return query(this.root,qsi, qei);
  }
  private int query(Node node,int qsi,int qei){
    if(node.start>=qsi&&node.end<=qei){
        return node.data;
    }else if(node.start>qei||node.end<qsi){
        return 0;
    }else{
        return query(node.left, qsi, qei)+query(node.right, qsi, qei);
    }
  }
  public void update(int index,int val){
    this.root.data=update(this.root,index, val);
  }
  private int update(Node node,int index,int val){
    if(index>=node.start&&index<=node.end){
        if(index==node.start&&index==node.end){
            node.data=val;
            return node.data;
        }else{
            int left=update(node.left,index, val);
            int right=update(node.right,index, val);
            node.data=left+right;
            return node.data;
        }
    }
    return node.data;
  }
  public static void main(String[] args) {
    int[] arr={0,4,5,7,9};
    SegmentTree tree=new SegmentTree(arr);
    System.out.println(tree.query(0, 4));
    tree.update(0, 10);
    System.out.println(tree.query(0, 4));
  }
}
