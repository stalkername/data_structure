package chapter3_tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class BinaryTree {

    // TODO 1. 二叉树的DFS遍历

    // 1.1 二叉树的递归遍历

    // 1.1.1 二叉树的递归前序遍历
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> mList = new ArrayList<>();
        preorderTraversal(root, mList);
        return mList;
    }

    private void preorderTraversal(TreeNode root, List<Integer> mList) {
        if (root == null) {
            return;
        }

        mList.add(root.value);
        preorderTraversal(root.left, mList);
        preorderTraversal(root.right, mList);
    }

    // 1.1.2 二叉树的递归中序遍历
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> mList = new ArrayList<>();
        inorderTraversal(root, mList);
        return mList;
    }

    private void inorderTraversal(TreeNode root, List<Integer> mList) {
        if (root == null) {
            return;
        }

        inorderTraversal(root.left, mList);
        mList.add(root.value);
        inorderTraversal(root.right, mList);
    }

    // 1.1.3 二叉树的递归后序遍历
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> mList = new ArrayList<>();
        postorderTraversal(root, mList);
        return mList;
    }

    private void postorderTraversal(TreeNode root, List<Integer> mList) {
        if (root == null) {
            return;
        }

        postorderTraversal(root.left, mList);
        postorderTraversal(root.right, mList);
        mList.add(root.value);
    }

    // 1.2 二叉树的非递归遍历

    // 1.2.1 二叉树的非递归前序遍历
    public List<Integer> preOrder(TreeNode root) {
        // 1. 根节点入栈
        // 2. 栈顶元素出栈，打印出栈节点的值
        // 3. 如果出栈的节点有右子节点，把它的右子节点添加到栈中
        // 4. 如果出栈的节点有左子节点，把它的左子节点添加到栈中
        // 5. 重复步骤2~4，直到栈为空
        List<Integer> preList = new ArrayList<>();
        if (root == null) {
            return preList;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root); // 根节点入栈
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop(); // 栈顶元素出栈
            preList.add(node.value); // 打印出栈节点的值

            // 先右子树入栈，再左子树入栈，保证左子树先访问
            if (node.right != null)
                stack.push(node.right); // 右子树入栈
            if (node.left != null)
                stack.push(node.left); // 左子树入栈
        }
        return preList;
    }

    // 1.2.2 二叉树的非递归中序遍历
    public List<Integer> infixOrder(TreeNode root) {
        // 1. 如果当前节点不为空，就沿着它的左子节点一直往下走，顺便把走过的节点全部入栈，直到没有左子节点为止
        // 2. 如果当前节点为空，栈顶元素出栈，访问它的值，然后转向它的右子树
        List<Integer> infixList = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        // 找当前节点的左子节点，一直找下去，直到为空
        while (root != null || !stack.isEmpty()) {
            while (root != null) {
                stack.push(root);
                root = root.left;
            }
            root = stack.pop(); // 节点出栈
            infixList.add(root.value); // 打印出栈节点的值
            root = root.right; // 遍历出栈节点的右子树
        }
        return infixList;
    }

    // 1.2.3 二叉树的非递归后序遍历
    public List<Integer> postOrder(TreeNode root) {
        List<Integer> posList = new ArrayList<>();
        if (root == null) {
            return posList;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root); // 根节点入栈
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop(); // 栈顶元素出栈
            posList.add(node.value); // 打印出栈节点的值

            // 先左子树入栈，再右子树入栈，保证右子树先访问
            if (node.left != null)
                stack.push(node.left); // 左子树入栈
            if (node.right != null)
                stack.push(node.right); // 右子树入栈
        }
        // 遍历的结果是：根->右->左，把它反转变成左->右->根，就是后序遍历的结果
        Collections.reverse(posList);
        return posList;
    }

    // TODO 2. 二叉树的BFS遍历

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        levelOrder(res, root, 0);
        return res;
    }

    private void levelOrder(List<List<Integer>> res, TreeNode root, int level) {
        if (root == null) {
            return;
        }
        // 首次到当前层，需要先创建当前层的列表
        if (level >= res.size()) {
            res.add(new ArrayList<>());
        }
        // 将当前节点的值添加到当前层的列表中
        res.get(level).add(root.value);
        // 递归遍历当前节点的左右子树，层数加1
        levelOrder(res, root.left, level + 1);
        levelOrder(res, root.right, level + 1);
    }

    // TODO 3. 二叉树的Morris遍历

    // 3.0 Morris遍历
    public void morrisTraversal(TreeNode root) {
        TreeNode current = root; // 记录当前访问的节点
        while (current != null) {
            if (current.left == null) {
                // 如果当前节点没有左子节点，直接访问当前节点，然后转向右子树
                System.out.print(current.value + " ");
                current = current.right;
            } else {
                // 如果当前节点有左子节点，找到当前节点的左子树中最右边的节点（中序遍历前驱节点）
                TreeNode pre = current.left;
                // 查找pre节点，如果右子节点不为空且不等于当前节点，继续往右子树走
                while (pre.right != null && pre.right != current) {
                    pre = pre.right;
                }
                System.out.print(current.value + " ");
                // 如果pre节点的右子节点为空，说明第一次访问pre节点，则current左子树没访问过
                if (pre.right == null) {
                    pre.right = current;
                    current = current.left;
                } else {
                    // 如果pre节点的右子节点不为空，说明第二次访问pre节点，则current左子树已经访问过了
                    pre.right = null;
                    current = current.right;
                }
            }
        }

    }

    // 3.1 Morris前序遍历
    public List<Integer> morrisPreorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        TreeNode current = root; // 记录当前访问的节点
        while (current != null) {
            if (current.left == null) {
                res.add(current.value); // 1. 没有左子节点
                current = current.right;
            } else {
                TreeNode pre = current.left;
                while (pre.right != null && pre.right != current) {
                    pre = pre.right;
                }
                if (pre.right == null) { // 第一次到当前节点
                    res.add(current.value); // 2. pre节点的右指针为空
                    pre.right = current;
                    current = current.left;
                } else { // 第二次到当前节点
                    pre.right = null;
                    current = current.right;
                }
            }
        }
        return res;
    }

    // 3.2 Morris中序遍历
    public List<Integer> morrisInorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        TreeNode current = root; // 记录当前访问的节点
        while (current != null) {
            if (current.left == null) {
                res.add(current.value); // 1. 没有左子节点
                current = current.right;
            } else {
                TreeNode pre = current.left;
                while (pre.right != null && pre.right != current) {
                    pre = pre.right;
                }
                if (pre.right == null) { // 第一次到当前节点
                    pre.right = current;
                    current = current.left;
                } else { // 第二次到当前节点
                    res.add(current.value); // 2. pre节点的右指针不为空
                    pre.right = null;
                    current = current.right;
                }
            }
        }
        return res;
    }

    // 3.3 Morris后序遍历
    public List<Integer> morrisPostorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        TreeNode current = root; // 记录当前访问的节点
        while (current != null) {
            if (current.left == null) {
                current = current.right; // 没有左子节点，直接转向右子树
            } else {
                TreeNode pre = current.left;
                while (pre.right != null && pre.right != current) {
                    pre = pre.right; // 找到当前节点的左子树中最右边的节点
                }
                if (pre.right == null) { // 第一次访问当前节点
                    pre.right = current; // 建立临时链接
                    current = current.left; // 转向左子树继续遍历
                } else { // 第二次访问当前节点
                    pre.right = null; // 恢复树的结构，去除临时链接
                    printList(current.left, res); // 逆序打印当前节点的左子树
                    current = current.right; // 转向右子树继续遍历
                }
            }
        }
        printList(root, res); // 最后逆序打印整棵树
        return res;
    }

    // 逆序打印
    private void printList(TreeNode node, List<Integer> posList) {
        int size = posList.size();
        while (node != null) {
            posList.add(size, node.value);
            node = node.right;
        }
    }

}
