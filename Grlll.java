import java.util.*;

class Grlll {
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }
    
    static void preOrder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }
    
    static void inOrder(Node root) {
        if (root == null) return;
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }
    
    static void postOrder(Node root) {
        if (root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }
    
    static void levelOrder(Node root) {
        if (root == null) return;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node current = q.poll();
            System.out.print(current.data + " ");
            if (current.left != null) q.add(current.left);
            if (current.right != null) q.add(current.right);
        }
    }
    
    static int height(Node root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }
    
    static Node buildFullBinaryTree() {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        return root;
    }
    
    static boolean isFull(Node root) {
        if (root == null) return true;
        if (root.left == null && root.right == null) return true;
        if (root.left != null && root.right != null)
            return isFull(root.left) && isFull(root.right);
        return false;
    }
    
    static Node insertBST(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) root.left = insertBST(root.left, data);
        else if (data > root.data) root.right = insertBST(root.right, data);
        return root;
    }
    
    static Node buildBST(int[] arr) {
        Node root = null;
        for (int num : arr) root = insertBST(root, num);
        return root;
    }
    
    static Node sortedArrayToBST(int[] arr, int start, int end) {
        if (start > end) return null;
        int mid = (start + end) / 2;
        Node node = new Node(arr[mid]);
        node.left = sortedArrayToBST(arr, start, mid - 1);
        node.right = sortedArrayToBST(arr, mid + 1, end);
        return node;
    }
    
    static Node buildBalancedTree(int[] sortedArr) {
        return sortedArrayToBST(sortedArr, 0, sortedArr.length - 1);
    }
    
    static Node insertLevelOrder(Node root, int data) {
        if (root == null) return new Node(data);
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node current = q.poll();
            if (current.left == null) {
                current.left = new Node(data);
                break;
            } else q.add(current.left);
            if (current.right == null) {
                current.right = new Node(data);
                break;
            } else q.add(current.right);
        }
        return root;
    }
    
    static void deleteDeepest(Node root, Node delNode) {
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        Node current = null;
        while (!q.isEmpty()) {
            current = q.poll();
            if (current == delNode) {
                current = null;
                return;
            }
            if (current.right != null) {
                if (current.right == delNode) {
                    current.right = null;
                    return;
                } else q.add(current.right);
            }
            if (current.left != null) {
                if (current.left == delNode) {
                    current.left = null;
                    return;
                } else q.add(current.left);
            }
        }
    }
    
    static Node deleteNode(Node root, int key) {
        if (root == null) return null;
        if (root.left == null && root.right == null) {
            if (root.data == key) return null;
            else return root;
        }
        Node keyNode = null, last = null;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            last = q.poll();
            if (last.data == key) keyNode = last;
            if (last.left != null) q.add(last.left);
            if (last.right != null) q.add(last.right);
        }
        if (keyNode != null) {
            int x = last.data;
            deleteDeepest(root, last);
            keyNode.data = x;
        }
        return root;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Полное бинарное дерево ===");
        Node fullTree = buildFullBinaryTree();
        System.out.print("PreOrder: "); preOrder(fullTree); System.out.println();
        System.out.print("InOrder: "); inOrder(fullTree); System.out.println();
        System.out.print("PostOrder: "); postOrder(fullTree); System.out.println();
        System.out.print("LevelOrder: "); levelOrder(fullTree); System.out.println();
        System.out.println("Высота: " + height(fullTree));
        System.out.println("isFull: " + isFull(fullTree));
        
        System.out.println("\n=== Бинарное дерево поиска ===");
        int[] bstValues = {50, 30, 70, 20, 40, 60, 80};
        Node bst = buildBST(bstValues);
        System.out.print("InOrder BST: "); inOrder(bst); System.out.println();
        
        System.out.println("\n=== Сбалансированное дерево ===");
        int[] sorted = {10, 20, 30, 40, 50, 60, 70};
        Node balanced = buildBalancedTree(sorted);
        System.out.print("InOrder Balanced: "); inOrder(balanced); System.out.println();
        System.out.println("Высота сбалансированного: " + height(balanced));
        
        System.out.println("\n=== Вставка по уровню и удаление ===");
        Node levelTree = null;
        for (int val : new int[]{1,2,3,4,5,6,7}) levelTree = insertLevelOrder(levelTree, val);
        System.out.print("До удаления: "); levelOrder(levelTree); System.out.println();
        levelTree = deleteNode(levelTree, 3);
        System.out.print("После удаления 3: "); levelOrder(levelTree); System.out.println();
    }
}