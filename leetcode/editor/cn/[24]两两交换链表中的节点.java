//给你一个链表，两两交换其中相邻的节点，并返回交换后链表的头节点。你必须在不修改节点内部的值的情况下完成本题（即，只能进行节点交换）。
//
//
//
// 示例 1：
//
//
//输入：head = [1,2,3,4]
//输出：[2,1,4,3]
//
//
// 示例 2：
//
//
//输入：head = []
//输出：[]
//
//
// 示例 3：
//
//
//输入：head = [1]
//输出：[1]
//
//
//
//
// 提示：
//
//
// 链表中节点的数目在范围 [0, 100] 内
// 0 <= Node.val <= 100
//
// Related Topics 递归 链表 👍 1232 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

/**
 * 解法1：两个一组翻转
 * 解法2：递归
 * 解法3：临时变量迭代
 */
class Solution {
    public ListNode swapPairs(ListNode head) {
        return solution3(head);
    }

    /**
     * 2个一组翻转
     * 时间复杂度 O(n)  n/k次停留，k次翻转
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1.参考leetcode25题，2个一组翻转
     */
    public ListNode solution1(ListNode head) {
        ListNode hair = new ListNode(0);
        hair.next = head;
        ListNode prev = hair;

        while (head != null) {
            ListNode tail = prev;
            for (int i = 0; i < 2; i++) {
                tail = tail.next;
                if (tail == null) {
                    return hair.next;
                }
            }

            ListNode next = tail.next;

            ListNode[] reverse = reverseNode(head, tail);
            head = reverse[0];
            tail = reverse[1];

            // 和前后节点建立关系
            prev.next = head;
            tail.next = next;

            // 更新prev和head的位置
            prev = tail;
            head = tail.next;
        }

        return hair.next;
    }

    private ListNode[] reverseNode(ListNode head, ListNode tail) {
        ListNode prev = tail.next;
        ListNode cur = head;
        while (prev != tail) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return new ListNode[]{tail, head};
    }

    /**
     * 递归
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.翻转一个节点的时候，先翻转一个节点下一个节点的再下一个节点；
     */
    public ListNode solution2(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode newHead = head.next;

        // 先翻转下一个节点
        head.next = solution2(newHead.next);
        
        // 交换前两个节点的关系
        newHead.next = head;

        return newHead;
    }

    /**
     * 迭代
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 1.和反转链表不同的是需要定义3个临时变量;
     * 2.使用一个虚拟头节点；
     */
    public ListNode solution3(ListNode head) {
        ListNode hair = new ListNode(0);
        hair.next = head;
        ListNode prev = hair;
        
        while (prev.next != null && prev.next.next != null) {
            ListNode node1 = prev.next;
            ListNode node2 = prev.next.next;
            
            // 依次变更prev、node1、node2
            prev.next = node2;
            node1.next = node2.next;
            node2.next = node1;
            
            // 向后推进
            prev = node1;
        }
        return hair.next;
    }


}
//leetcode submit region end(Prohibit modification and deletion)
