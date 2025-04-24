//输入一个链表，输出该链表中倒数第k个节点。为了符合大多数人的习惯，本题从1开始计数，即链表的尾节点是倒数第1个节点。
//
// 例如，一个链表有 6 个节点，从头节点开始，它们的值依次是 1、2、3、4、5、6。这个链表的倒数第 3 个节点是值为 4 的节点。
//
//
//
// 示例：
//
//
//给定一个链表: 1->2->3->4->5, 和 k = 2.
//
//返回链表 4->5.
// Related Topics 链表 双指针 👍 328 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode(int x) { val = x; }
 * }
 */

import java.util.List;

/**
 * 解法1：两次遍历
 * 解法2：快慢指针
 */
class Solution {
    public ListNode getKthFromEnd(ListNode head, int k) {
        return solution0(head, k);
    }

    /**
     * 遍历长度后顺序查找
     * 时间复杂度 O(n)   遍历两次
     * 空间复杂度 O(1)
     */
    public ListNode solution1(ListNode head, int k) {
        int n = 0;
        ListNode temp = head;
        while (temp != null) {
            temp = temp.next;
            n++;
        }
        ListNode ret = head;
        for (int i = 0; i < n - k; i++) {
            ret = ret.next;
        }
        return ret;
    }

    /**
     * 双指针 相同起点
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public ListNode solution2(ListNode head, int k) {
        ListNode fast = head;
        ListNode slow = head;

        for (int i = 0; i < k; i++) {
            if (fast == null) { // 这里可以提前判断链表长度是否满足
                return null;
            }
            fast = fast.next;
        }

        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }

    public ListNode solution0(ListNode head, int k) {
        if (head == null) {
            return head;
        }

        ListNode fast = head;
        for (int i = 0; i < k; i++) {
            if (fast == null) {
                return null;
            }
            fast = fast.next;
        }

        ListNode slow = head;
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        return slow;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
