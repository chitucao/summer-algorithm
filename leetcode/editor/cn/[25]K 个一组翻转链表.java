//给你一个链表，每 k 个节点一组进行翻转，请你返回翻转后的链表。
//
// k 是一个正整数，它的值小于或等于链表的长度。
//
// 如果节点总数不是 k 的整数倍，那么请将最后剩余的节点保持原有顺序。
//
// 进阶：
//
//
// 你可以设计一个只使用常数额外空间的算法来解决此问题吗？
// 你不能只是单纯的改变节点内部的值，而是需要实际进行节点交换。
//
//
//
//
// 示例 1：
//
//
//输入：head = [1,2,3,4,5], k = 2
//输出：[2,1,4,3,5]
//
//
// 示例 2：
//
//
//输入：head = [1,2,3,4,5], k = 3
//输出：[3,2,1,4,5]
//
//
// 示例 3：
//
//
//输入：head = [1,2,3,4,5], k = 1
//输出：[1,2,3,4,5]
//
//
// 示例 4：
//
//
//输入：head = [1], k = 1
//输出：[1]
//
//
//
//
//
// 提示：
//
//
// 列表中节点的数量在范围 sz 内
// 1 <= sz <= 5000
// 0 <= Node.val <= 1000
// 1 <= k <= sz
//
// Related Topics 递归 链表 👍 1465 👎 0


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
 * 解法1:模拟
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        return solution0(head, k);
    }

    /**
     * 模拟
     * 时间复杂度 O(n) 指针做n/k个次停留，每次进行一次O(k)的翻转操作
     * 空间复杂度 O(1) 这里是递归的方式不消耗栈空间
     * #思路
     * 1.定义一个虚拟头节点hair，用hair.next作为返回结果，可以省去很多操作；
     * 2.每k个元素做一次链表翻转，然后连接前面和后面的链表，更新prev和head的指针位置；
     */
    public ListNode solution1(ListNode head, int k) {
        ListNode hair = new ListNode(0);
        hair.next = head;

        ListNode prev = hair;   // 前节点
        while (head != null) {
            // 找到尾节点,并且判断后续长度是否足够反转
            ListNode tail = prev;   // 尾节点
            for (int i = 0; i < k; i++) {
                tail = tail.next;
                if (tail == null) {
                    return hair.next;   // 这里相当于末尾没有做反转
                }
            }

            ListNode next = tail.next;  // 后节点

            // 区域反转
            prev.next = null;
            tail.next = null;
            reverseNode(head);

            // 连接这一段链表和之前之后的链表
            prev.next = tail;
            head.next = next;

            // 更新下一段链表中prev和head的位置## 注意这里的指针 ##
            prev = head;
            head = next;
        }
        return hair.next;
    }

    // 这里除了翻转链表，还在返回数组中翻转了head和tail的位置
    // 这里的终止条件巧妙的利用了prev != tail (prev是新链表的头节点)
    private void reverseNode(ListNode head) {
        ListNode prev = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
    }

    public ListNode solution0(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode hair = new ListNode();
        hair.next = head;
        ListNode pre = hair;

        while (head != null) {
            ListNode tail = pre;
            for (int i = 0; i < k; i++) {
                tail = tail.next;
                if (tail == null) {
                    return hair.next;
                }
            }
            ListNode next = tail.next;

            pre.next = null;
            tail.next = null;

            reverseNode0(head);

            pre.next = tail;
            head.next = next;

            pre = head;
            head = next;
        }

        return hair.next;

    }

    private void reverseNode0(ListNode head) {
        ListNode pre = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = pre;

            pre = cur;
            cur = next;
        }
    }

}
//leetcode submit region end(Prohibit modification and deletion)
