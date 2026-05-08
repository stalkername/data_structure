package chapter3_tree;

class Solution3_1 {
    // TODO 二叉树的特性习题

    // 1. 二叉树的最大深度
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        return Math.max(leftDepth, rightDepth) + 1;
    }

    // 2. 二叉树的最小深度
    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = minDepth(root.left);
        int rightDepth = minDepth(root.right);
        if (leftDepth == 0 || rightDepth == 0) {
            return leftDepth + rightDepth + 1;
        }
        return Math.min(leftDepth, rightDepth) + 1;
    }

    // 3. 相同的树
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        if (p.value != q.value) {
            return false;
        }
        boolean leftSame = isSameTree(p.left, q.left);
        boolean rightSame = isSameTree(p.right, q.right);
        return leftSame && rightSame;
    }

    // 4. 对称二叉树
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return isMirror(root.left, root.right);
    }

    public boolean isMirror(TreeNode leftNode, TreeNode rightNode) {
        if (leftNode == null && rightNode == null) {
            return true;
        }
        if (leftNode == null || rightNode == null) {
            return false;
        }
        if (leftNode.value != rightNode.value) {
            return false;
        }
        boolean outerMirror = isMirror(leftNode.left, rightNode.right);
        boolean innerMirror = isMirror(leftNode.right, rightNode.left);
        return outerMirror && innerMirror;
    }

    // 5. 判断子树
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) {
            return false;
        }
        if (isSameTree(root, subRoot)) {
            return true;
        }
        boolean leftSubtree = isSubtree(root.left, subRoot);
        boolean rightSubtree = isSubtree(root.right, subRoot);
        return leftSubtree || rightSubtree;
    }

    // 6. 验证二叉搜索树
    TreeNode prev;

    public boolean isValidBST(TreeNode root) {
        if (root == null) {
            return true;
        }
        if (!isValidBST(root.left)) {
            return false;
        }
        if (prev != null && root.value <= prev.value) {
            return false;
        }
        prev = root;
        return isValidBST(root.right);
    }

}

public class Question3_1 {
//    public static void main(String[] args) {
//        // TODO 测试代码
//
//        Solution3_1 solution = new Solution3_1();
//
//        // 测试1：二叉树的最大深度
//        TreeNode node1 = new TreeNode(13);
//        TreeNode node2 = new TreeNode(42);
//        TreeNode node3 = new TreeNode(23);
//        TreeNode node4 = new TreeNode(47);
//        TreeNode node5 = new TreeNode(35);
//        TreeNode node6 = new TreeNode(2);
//        TreeNode node7 = new TreeNode(14);
//        TreeNode node8 = new TreeNode(21);
//        node1.left = node2;
//        node1.right = node3;
//        node2.left = node4;
//        node3.left = node5;
//        node3.right = node6;
//        node4.left = node8;
//        node6.right = node7;
//
//        int maxDepth = solution.maxDepth(node1);
//        System.out.println("二叉树的最大深度: " + maxDepth); // 输出: 4
//
//        // 测试2：二叉树的最小深度
//        int minDepth = solution.minDepth(node1);
//        System.out.println("二叉树的最小深度: " + minDepth); // 输出: 3
//
//        // 测试3：相同的树
//        TreeNode n1 = new TreeNode(13);
//        TreeNode n2 = new TreeNode(42);
//        TreeNode n3 = new TreeNode(23);
//        TreeNode n4 = new TreeNode(47);
//        TreeNode n5 = new TreeNode(35);
//        TreeNode n6 = new TreeNode(2);
//        TreeNode n7 = new TreeNode(14);
//        TreeNode n8 = new TreeNode(21);
//        n1.left = n2;
//        n1.right = n3;
//        n2.left = n4;
//        n3.left = n5;
//        n3.right = n6;
//        n4.left = n8;
//        n6.right = n7;
//
//        boolean sameTree = solution.isSameTree(node1, n1);
//        System.out.println("两棵树是否相同: " + sameTree); // 输出: true
//
//        // 测试4：对称二叉树(镜像二叉树)
//        TreeNode s1 = new TreeNode(1);
//        TreeNode s2 = new TreeNode(2);
//        TreeNode s3 = new TreeNode(2);
//        TreeNode s4 = new TreeNode(3);
//        TreeNode s5 = new TreeNode(4);
//        TreeNode s6 = new TreeNode(4);
//        TreeNode s7 = new TreeNode(3);
//        s1.left = s2;
//        s1.right = s3;
//        s2.left = s4;
//        s2.right = s5;
//        s3.left = s6;
//        s3.right = s7;
//
//        boolean symmetric = solution.isSymmetric(s1);
//        System.out.println("二叉树是否对称: " + symmetric); // 输出: true
//        System.out.println("二叉树互为镜像: " + solution.isMirror(s2, s3)); // 输出: true
//
//        // 测试5：判断子树
//        TreeNode subRoot = new TreeNode(23);
//        subRoot.left = node5;
//        subRoot.right = node6;
//        boolean isSubtree = solution.isSubtree(node1, subRoot);
//        System.out.println("subRoot是否是root的子树: " + isSubtree); // 输出: true
//
//        subRoot.right = node5;
//        subRoot.left = node6;
//        boolean isSubtree2 = solution.isSubtree(node1, subRoot);
//        System.out.println("subRoot是否是root的子树: " + isSubtree2); // 输出: false
//
//        // 测试6：验证二叉搜索树
//        TreeNode bst1 = new TreeNode(2);
//        TreeNode bst2 = new TreeNode(1);
//        TreeNode bst3 = new TreeNode(3);
//        TreeNode bst4 = new TreeNode(4);
//        TreeNode bst5 = new TreeNode(0);
//        bst1.left = bst2;
//        bst1.right = bst3;
//        bst2.left = bst5;
//        bst3.right = bst4;
//        boolean validBST = solution.isValidBST(bst1);
//        System.out.println("二叉树是否是有效的二叉搜索树: " + validBST); // 输出: true
//
//    }
}
