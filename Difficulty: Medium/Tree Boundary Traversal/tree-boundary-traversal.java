/* Structure of a Binary Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    ArrayList<Integer> al = new ArrayList<>();
    public ArrayList<Integer> boundaryTraversal(Node root) {
        al = new ArrayList<>();
        if (root == null) return al;
        if (!isLeaf(root)) {
            al.add(root.data);
        }
        left_ele(root.left);
        leaf_ele(root);
        right_ele(root.right);

        return al;
    }
    boolean isLeaf(Node node) {
        return node.left == null && node.right == null;
    }
    void left_ele(Node root) {
        if (root == null || isLeaf(root)) return;

        al.add(root.data);
        if (root.left != null) {
            left_ele(root.left);
        } else {
            left_ele(root.right);
        }
    }
    void leaf_ele(Node root) {
        if (root == null) return;
        if (isLeaf(root)) {
            al.add(root.data);
            return;
        }
        leaf_ele(root.left);
        leaf_ele(root.right);
    }
    void right_ele(Node root) {
        if (root == null || isLeaf(root)) return;
        if (root.right != null) {
            right_ele(root.right);
        } else {
            right_ele(root.left);
        }
        al.add(root.data);
    }
}
