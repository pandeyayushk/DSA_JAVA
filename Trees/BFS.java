package Trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
   }
}
public class BFS {
    public List<List<Integer>> levelOrder(TreeNode root) {
        //Add first element in Queue
        //Then run a loop for queue not empty
        //inside run another loop for queue size 
        //add children and then pop the element
        if(root==null)return new ArrayList<>();
        Queue<TreeNode> queue=new ArrayDeque<>();
        List<List<Integer>> ans=new ArrayList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            List<Integer> level=new ArrayList<>();
            int size=queue.size();
            for(int i=0;i<size;i++){
                TreeNode popped=queue.poll();
                if(popped.left!=null){
                    queue.offer(popped.left);
                }
                if(popped.right!=null){
                    queue.offer(popped.right);
                }
                level.add(popped.val);
            }
            ans.add(level);
        }
        return ans;
    }


    //Leetcode average of level sum
    public List<Double> averageOfLevels(TreeNode root) {
        if(root==null)return new ArrayList<>();
        Queue<TreeNode> queue=new ArrayDeque<>();
        List<Double> ans=new ArrayList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            Double levelSum=0.0;
            int size=queue.size();
            for(int i=0;i<size;i++){
                TreeNode popped=queue.poll();
                if(popped.left!=null){
                    queue.offer(popped.left);
                }
                if(popped.right!=null){
                    queue.offer(popped.right);
                }
                levelSum+=popped.val;
            }
            ans.add(levelSum/size);
        }
        return ans;
    }

    public TreeNode findSuccessor(TreeNode root,int key){
        if(root==null)return null;
        Queue<TreeNode> queue=new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int size=queue.size();
            for(int i=0;i<size;i++){
                TreeNode popped=queue.poll();
                if(popped.left!=null){
                    queue.offer(popped.left);
                }
                if(popped.right!=null){
                    queue.offer(popped.right);
                }
                if(popped.val==key){
                    return queue.peek();
                }
            }
        }
        return null;
    }

    //Zig Zag traversal
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        //Implement a BFS traversal first
        //Maitain a boolean to reverse the result each level starting from false
        //When true reverse the level array list
        //After each level flip the boolean
        if(root==null)return new ArrayList<>();
        Queue<TreeNode> queue=new ArrayDeque<>();
        List<List<Integer>> ans=new ArrayList<>();
        queue.offer(root);
        boolean reversed = false;
        while(!queue.isEmpty()){
            List<Integer> level=new ArrayList<>();
            int size=queue.size();
            for(int i=0;i<size;i++){
                TreeNode popped=queue.poll();
                if(popped.left!=null){
                    queue.offer(popped.left);
                }
                if(popped.right!=null){
                    queue.offer(popped.right);
                }
                level.add(popped.val);
            }
            if(reversed){
                List<Integer> reverse=new ArrayList<>();
                for(int i=level.size()-1;i>=0;i--){
                    reverse.add(level.get(i));
                }
                ans.add(reverse);
            }else{
                ans.add(level);
            }
            reversed= !reversed;
        }
        return ans;
    }
}
