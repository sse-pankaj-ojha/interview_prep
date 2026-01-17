package dataStructures.btree;

import java.util.LinkedList;
import java.util.Queue;

public class BTreeImpl {
    static class BTreeNode {
        int data;
        BTreeNode left;
        BTreeNode right;

        BTreeNode(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BTree{
        static int idx = -1;
        BTreeNode buildTree(int[] arr) {
            idx++;
            if (arr[idx] == -1) {
                return null;
            }
            BTreeNode newNode = new BTreeNode(arr[idx]);
            newNode.left = buildTree(arr);
            newNode.right = buildTree(arr);
            return newNode;
        }
    }

    static void main() {
        int[] arr = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BTree impl = new BTree();
        BTreeNode root = impl.buildTree(arr);

        /*
        preOrder(root);
        System.out.println();
        inOrder(root);
        System.out.println();
        postOrder(root);
        System.out.println();
        levelOrder(root);
        */

        int height  = diameter(root);
        System.out.println(height);
    }

    static void levelOrder(BTreeNode root) {
        if (root == null) return;
        Queue<BTreeNode> queue = new LinkedList<>();
        queue.add(root);
        queue.add(null);
        while(!queue.isEmpty()){
            BTreeNode curr = queue.remove();
            if(curr == null){
                System.out.println();
                if(queue.isEmpty()){
                    break;
                }
                queue.add(null);
            } else {
                System.out.print(curr.data + " ");
                if(curr.left!=null)
                    queue.add(curr.left);
                if(curr.right!=null)
                    queue.add(curr.right);
            }
        }
    }


    static void preOrder(BTreeNode root){
        //root -> left -->right
        if(root == null)
            return;
        System.out.print(root.data + " -- ");
        preOrder(root.left);
        preOrder(root.right);
    }

    static void inOrder(BTreeNode root){
        //left -> root -->right
        if(root == null)
            return;
        inOrder(root.left);
        System.out.print(root.data + " -- ");
        inOrder(root.right);
    }

    static void postOrder(BTreeNode root){
        //left -->right --> root
        if(root == null)
            return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " -- ");
    }

    static int countOfNodes(BTreeNode root){
        if(root ==null) return 0;
        return countOfNodes(root.left) + countOfNodes(root.right) + 1;
    }

    static int sumOfNodes(BTreeNode root){
        if(root == null) return 0;
        return sumOfNodes(root.left) + sumOfNodes(root.right) + root.data;
    }

    static int height(BTreeNode root){
        if(root == null) return 0;
        return Math.max(height(root.left), height(root.right)) + 1;
    }


    static int diameter(BTreeNode root){
        if(root == null) return 0;
        int diamLeft = diameter(root.left);
        int diamRight = diameter(root.right);
        int diamRoot = height(root.left) + height(root.right)+1;

        return Math.max(diamRoot, Math.max(diamRight, diamLeft));

    }

}


