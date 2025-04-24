//给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
//
//
//
//
// 示例 1：
//
//
//输入：head = [1,2,3,4,5]
//输出：[5,4,3,2,1]
//
//
// 示例 2：
//
//
//输入：head = [1,2]
//输出：[2,1]
//
//
// 示例 3：
//
//
//输入：head = []
//输出：[]
//
//
//
//
// 提示：
//
//
// 链表中节点的数目范围是 [0, 5000]
// -5000 <= Node.val <= 5000
//
//
//
//
// 进阶：链表可以选用迭代或递归方式完成反转。你能否用两种方法解决这道题？
//
//
// Related Topics 递归 链表 👍 2034 👎 0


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
 * 解法1：递归
 * 解法2：迭代
 */
class Solution {

    public ListNode reverseList(ListNode head) {
        return solution0(head);
    }

    /**
     * 递归
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 翻转当前节点的时候翻转当前节点的下一个节点，然后修改当前节点和下一个节点的关系，最后返回递归到的最后一个系欸但
     */
    public ListNode solution1(ListNode head) {
        /**
         * 1.head == null       特殊情况 链表为空
         * 2.head.next == null  递归终止条件，找到最后一个节点开始反转
         */
        if (head == null || head.next == null) {
            return head;
        }

        ListNode next = head.next;
        ListNode newHead = solution1(next);  // 这里表示next到后面这段已经反转了

        // 这里反转前面这段head和next的关系
        next.next = head;
        head.next = null;
        return newHead;
    }

    /**
     * 迭代
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public ListNode solution2(ListNode head) {
        ListNode pre = null;    // 暂存，用于两两改变引用关系
        ListNode cur = head;

        while (cur != null) {   // 这里不用next，因为最后一个元素也需要处理

            ListNode next = cur.next;   // 暂存下一个位置，为下面改变引用关系作准备
            cur.next = pre;  // 反转pre和cur

            // 偏移下一个位置
            pre = cur;
            cur = next;
        }

        // 注意返回pre，因为迭代的退出条件是cur此时为null
        return pre;
    }


    public ListNode solution0(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

//        ListNode pre = null;
//        ListNode cur = head;
//        while (cur != null) {
//            ListNode next = cur.next;
//            cur.next = pre;
//
//            pre = cur;
//            cur = next;
//        }
//        return pre;
//        ListNode next = head.next;
//        ListNode newHead = solution0(head.next);
//
//        next.next = head;
//        head.next = null;
//
//        return newHead;

//        ListNode pre = null;
//        ListNode cur = head;
//        while (cur!=null){
//            ListNode next = cur.next;
//            cur.next = pre;
//
//            pre = cur;
//            cur = next;
//        }
//        return pre;

        ListNode next = head.next;
        ListNode newHead = solution0(head.next);

        next.next = head;
        head.next = null;

        return newHead;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
