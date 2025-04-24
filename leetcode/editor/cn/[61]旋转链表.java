//给你一个链表的头节点 head ，旋转链表，将链表每个节点向右移动 k 个位置。
//
//
//
// 示例 1：
//
//
//输入：head = [1,2,3,4,5], k = 2
//输出：[4,5,1,2,3]
//
//
// 示例 2：
//
//
//输入：head = [0,1,2], k = 4
//输出：[2,0,1]
//
//
//
//
// 提示：
//
//
// 链表中节点的数目在范围 [0, 500] 内
// -100 <= Node.val <= 100
// 0 <= k <= 2 * 10⁹
//
// Related Topics 链表 双指针 👍 722 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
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
 * 解法1：闭合为环
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        return solution0(head, k);
    }

    /**
     * 闭合为环
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public ListNode solution1(ListNode head, int k) {
        if (k == 0 || head == null || head.next == null) {
            return head;
        }

        // 1.移动到末尾，同时计算总长度
        int n = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            n++;
        }

        // 2.计算出新链表头节点的偏移量
        int offset = n - k % n;

        // 不做偏移的情况
        if (offset == n) {
            return head;
        }

        // 这里合并成环
        tail.next = head;

        // 3.移动到新头节点的前面
        while (offset-- > 0) {
            tail = tail.next;
        }

        ListNode newHead = tail.next;
        tail.next = null;
        return newHead;
    }

    public ListNode solution0(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int n = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            n++;
        }

        int offset = n - k % n;
        if (offset == n) {
            return head;
        }

        tail.next = head;

        while (offset-- > 0) {
            tail = tail.next;
        }

        ListNode newHead = tail.next;
        tail.next = null;
        return newHead;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
