package chapter3_tree;

class Solution3_3 {

    // TODO 二叉树的深度优先搜索习题

    // 1. 平衡二叉树

    // 自顶向下
    public boolean isBalanced1(TreeNode root) {
        if (root == null) {
            return true;
        }
        if (Math.abs(depth1(root.left) - depth1(root.right)) > 1) {
            return false;
        }
        return isBalanced1(root.left) && isBalanced1(root.right);
    }

    public int depth1(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return Math.max(depth1(node.left), depth1(node.right)) + 1;
    }

    // 自底向上
    public boolean isBalanced(TreeNode root) {
        return depth(root) != -1;
    }

    public int depth(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = depth(node.left);
        int right = depth(node.right);
        if (left == -1 || right == -1 || Math.abs(left - right) > 1) {
            return -1;
        }
        return Math.max(left, right) + 1;
    }

    // 2. 二叉树的最大路径和

    // 3. 二叉树的直径
    int max = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        maxDepth(root);
        return max;
    }

    // 计算二叉树的深度
    private int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        max = Math.max(max, left + right);
        return Math.max(left, right) + 1;
    }

}

public class Question3_3 {
    public static void main(String[] args) {

        // TODO 测试

        Solution3_3 solution = new Solution3_3();

        // 1. 平衡二叉树
        TreeNode node1 = new TreeNode(1);
        TreeNode node2 = new TreeNode(2);
        TreeNode node3 = new TreeNode(3);
        node1.left = node2;
        node2.right = node3;
        boolean flag = solution.isBalanced1(node1);
        System.out.println("是否平衡二叉树（自顶向下）: " + flag);

        TreeNode node4 = new TreeNode(10);
        TreeNode node5 = new TreeNode(20);
        TreeNode node6 = new TreeNode(30);
        TreeNode node7 = new TreeNode(40);
        TreeNode node8 = new TreeNode(60);
        node4.left = node5;
        node4.right = node6;
        node5.left = node7;
        node5.right = node8;
        flag = solution.isBalanced(node4);
        System.out.println("是否平衡二叉树（自底向上）: " + flag);

        // 3. 二叉树的直径
        System.out.println("二叉树的直径: " + solution.diameterOfBinaryTree(node4));

    }

}
