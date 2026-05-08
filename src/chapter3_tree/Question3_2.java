package chapter3_tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution3_2 {
    // TODO 二叉树层次遍历习题

    // 1. 二叉树的右视图
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levalCount = queue.size(); // 每层的节点数量
            while (levalCount-- > 0) {
                TreeNode cur = queue.poll();
                if (levalCount == 0) { // 每层的最后一个节点是我们需要的
                    result.add(cur.value);
                }
                if (cur.left != null) {
                    queue.offer(cur.left);
                }
                if (cur.right != null) {
                    queue.offer(cur.right);
                }
            }
        }
        return result;
    }

    // 2. 二叉树中所有左叶子节点的和
    public int leftLeavesSum(TreeNode root) {
        int sum = 0;
        if (root == null) {
            return sum;
        }
        Queue<TreeNode> queue = new LinkedList<>(); // 节点队列
        Queue<Boolean> queueDir = new LinkedList<>(); // 是否是左子节点队列
        queue.offer(root);
        queueDir.offer(false); // 根节点不是左子节点
        while (!queue.isEmpty()) {
            // 同时入队
            TreeNode cur = queue.poll();
            boolean isLeft = queueDir.poll();
            if (cur.left == null && cur.right == null) {
                // 到叶子节点，如果当前节点是左子节点就累加
                if (isLeft)
                    sum += cur.value;
            } else {
                if (cur.left != null) {
                    queue.offer(cur.left);
                    queueDir.offer(true); // 左子节点入队，标记为true
                }
                if (cur.right != null) {
                    queue.offer(cur.right);
                    queueDir.offer(false); // 右子节点入队，标记为false
                }
            }
        }
        return sum;
    }

    // 3. 堂兄弟节点
    public ArrayList<Integer> printCousins(TreeNode root, TreeNode node) {
        ArrayList<Integer> res = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levalCount = queue.size(); // 每层的节点数量
            boolean found = false; // 下一层是否有node节点
            while (levalCount-- > 0) {
                TreeNode cur = queue.poll();
                if (cur.left == node || cur.right == node) {
                    found = true;
                } else {
                    if (cur.left != null) {
                        queue.offer(cur.left);
                    }
                    if (cur.right != null) {
                        queue.offer(cur.right);
                    }
                }
            }
            if (found) {
                while (!queue.isEmpty())
                    res.add(queue.poll().value);
                break;
            }
        }
        return res;

    }

    // 4. 完全二叉树检验
    public boolean isCompleteTree(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (queue.peek() != null) {
            TreeNode cur = queue.poll();
            // 把左右子节点添加到队列，不需要判断是否为空
            queue.offer(cur.left);
            queue.offer(cur.right);
        }
        // 直到遇到第一个空节点，判断队列中是否还有非空节点
        while (!queue.isEmpty() && queue.peek() == null) {
            queue.poll();
        }
        return queue.isEmpty();
    }

    // 5. 二叉树最大宽度
    public int widthOfBinaryTree(TreeNode root) {
        int max = 1; // 最大宽度
        root.value = 1; // 根节点编号为1
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levalCount = queue.size(); // 每层的节点数量
            if (levalCount > 1) {
                max = Math.max(max, queue.peekLast().value - queue.peekFirst().value + 1); // 更新最大宽度
            }
            while (levalCount-- > 0) {
                TreeNode cur = queue.poll();
                int pos = cur.value; // 当前节点编号
                if (cur.left != null) {
                    cur.left.value = pos << 1; // 左子节点编号为父节点编号的2倍
                    queue.offer(cur.left);
                }
                if (cur.right != null) {
                    cur.right.value = (pos << 1) + 1; // 右子节点编号为父节点编号的2倍加1
                    queue.offer(cur.right);
                }
            }
        }
        return max;
    }

}

public class Question3_2 {

//    // 测试代码
//    public static void main(String[] args) {
//
//        Solution3_2 solution = new Solution3_2();
//
//        TreeNode root = new TreeNode(10);
//        root.left = new TreeNode(2);
//        root.right = new TreeNode(3);
//        root.left.left = new TreeNode(7);
//        root.left.right = new TreeNode(8);
//        root.right.left = new TreeNode(12);
//        root.right.right = new TreeNode(15);
//        root.right.right.right = new TreeNode(14);
//
//        System.out.println("二叉树的右视图: " + solution.rightSideView(root));
//
//        System.out.println("二叉树中所有左叶子节点的和: " + solution.leftLeavesSum(root));
//
//        TreeNode node = root.left.right; // 节点8
//        System.out.println("节点8的堂兄弟节点: " + solution.printCousins(root, node));
//
//        System.out.println("二叉树是否为完全二叉树: " + solution.isCompleteTree(root));
//
//        System.out.println("二叉树的最大宽度: " + solution.widthOfBinaryTree(root));
//    }

}
