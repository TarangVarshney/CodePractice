package practice.tree;

import java.util.LinkedList;
import java.util.Queue;

public class InvertTree {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        invertTree(root);
    }

    public static TreeNode invertTree(TreeNode root) {
        if(root == null) return null;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int level =0;
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0;i<size;i++){
                TreeNode node = queue.poll();
                if(node.left!= null) queue.offer(node.left);
                if(node.right!= null) queue.offer(node.right);
            }
            level++;
        }
        System.out.print(level);
        return null;


//        Stack<TreeNode> stack = new Stack<>();
//        stack.push(root);
//        while(!stack.isEmpty()){
//            TreeNode node = stack.pop();
//            TreeNode temp = node.left;
//            node.left = node.right;
//            node.right = temp;
//            if(node.left!=null) stack.push(node);
//            if(node.right!=null) stack.push(node);
//        }


//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.offer(root);
//
//        while(!queue.isEmpty()){
//            TreeNode node = queue.poll();
//            TreeNode temp = node.left;
//            node.left = node.right;
//            node.right = temp;
//            if(node.left != null) queue.offer(node.left);
//            if (node.right != null) queue.offer(node.right);
//        }
        //return root;
    }
}
