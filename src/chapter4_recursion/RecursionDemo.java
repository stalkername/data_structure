package chapter4_recursion;

import java.util.ArrayList;
import java.util.List;

class LinkedListNode {
    int value;
    LinkedListNode next;

    public LinkedListNode(int value) {
        this.value = value;
        this.next = null;
    }
}

class LinkedList {
    LinkedListNode head;

    public LinkedList() {
        this.head = null;
    }

    // 添加节点到链表末尾
    public void add(int value) {
        LinkedListNode newNode = new LinkedListNode(value);
        if (head == null) {
            head = newNode;
        } else {
            LinkedListNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // 打印链表
    public void printList(LinkedListNode node) {
        LinkedListNode current = node;
        while (current != null) {
            System.out.print(current.value + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

}

class RecursionSolution {

    // TODO 递归算法习题

    // 1. 反转链表
    public LinkedListNode reverseList(LinkedListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        LinkedListNode backHead = head.next;
        LinkedListNode backList = reverseList(backHead);
        backHead.next = head;
        head.next = null;
        return backList;
    }

    // 3. 删除链表的倒数第n个节点
    public LinkedListNode removeNthFromEnd(LinkedListNode head, int n) {
        int pos = length(head, n);
        if (pos == n) {
            return head.next;
        }
        return head;
    }

    // 获取链表的长度
    public int length(LinkedListNode head, int n) {
        if (head == null) {
            return 0;
        }
        int pos = length(head.next, n);
        if (++pos == n + 1) {
            head.next = head.next.next;
        }
        return pos;
    }

    // 4. 生成括号
    public List<String> allParenthesis(int n) {
        List<String> res = new ArrayList<>();
        dfs(res, 0, 0, n, "");
        return res;
    }

    /**
     * @param res:    返回结果
     * @param left:   左括号的使用数量
     * @param right:  右括号的使用数量
     * @param n
     * @param curStr: 当前节点的字符串
     */
    private void dfs(List<String> res, int left, int right, int n, String curStr) {
        if (left == n && right == n) {
            res.add(curStr);
            return;
        }
        if (left < n) {
            dfs(res, left + 1, right, n, curStr + "(");
        }
        if (right < left) {
            dfs(res, left, right + 1, n, curStr + ")");
        }
    }

}

public class RecursionDemo {

    public static void main(String[] args) {

        // TODO 测试
        RecursionSolution solution = new RecursionSolution();

        // 1. 反转链表
        LinkedList linkedList = new LinkedList();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.add(4);
        linkedList.add(5);

        System.out.println("Original list:");
        linkedList.printList(linkedList.head);

        LinkedListNode reversedHead = solution.reverseList(linkedList.head);

        System.out.println("Reversed list:");
        linkedList.printList(reversedHead);

        // 3. 删除链表的倒数第n个节点
        LinkedListNode node = solution.removeNthFromEnd(reversedHead, 2);
        System.out.print("List after removing 2nd node from the end:  ");
        linkedList.printList(node);

        node = solution.removeNthFromEnd(node, 4);
        System.out.print("List after removing 1st node:  ");
        linkedList.printList(node);

        // 4. 生成括号
        List<String> parentheses = solution.allParenthesis(3);
        System.out.println("All combinations of well-formed parentheses for n=3:");
        for (String s : parentheses) {
            System.out.print(s + "\t");
        }

    }

}
