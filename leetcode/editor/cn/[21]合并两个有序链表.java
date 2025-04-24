//将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。
//
//
//
// 示例 1：
//
//
//输入：l1 = [1,2,4], l2 = [1,3,4]
//输出：[1,1,2,3,4,4]
//
//
// 示例 2：
//
//
//输入：l1 = [], l2 = []
//输出：[]
//
//
// 示例 3：
//
//
//输入：l1 = [], l2 = [0]
//输出：[0]
//
//
//
//
// 提示：
//
//
// 两个链表的节点数目范围是 [0, 50]
// -100 <= Node.val <= 100
// l1 和 l2 均按 非递减顺序 排列
//
// Related Topics 递归 链表 👍 1974 👎 0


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


import java.util.List;

/**
 * 解法1：递归
 * 解法2：迭代
 */
class Solution {

//    public class ListNode {
//        int val;
//        ListNode next;
//
//        ListNode() {
//        }
//
//        ListNode(int val) {
//            this.val = val;
//        }
//
//        ListNode(int val, ListNode next) {
//            this.val = val;
//            this.next = next;
//        }
//    }


    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        return solution0(l1, l2);
    }

    /**
     * 递归
     * 时间复杂度 O(m+n)
     * 空间复杂度 O(m+n)
     * <p>
     * 思路
     * 1.比较两个链表的头节点，取其中较小的那个，并将其next指向后续的递归比较
     * 需要考虑其中一个链表为空的情况，直接返回剩下的那个链表
     */
    public ListNode solution1(ListNode l1, ListNode l2) {

        // 终止条件，其中一个链表为空
        if (l1 == null) {
            return l2;
        }
        if (l2 == null) {
            return l1;
        }

        // 每次返回head节点
        ListNode head;
        if (l1.val <= l2.val) {
            head = l1;
            head.next = solution1(l1.next, l2);
        } else {
            head = l2;
            head.next = solution1(l1, l2.next);
        }
        return head;
    }

    /**
     * 迭代
     * 时间复杂度 O(m+n)
     * 空间复杂度 O(1)
     * #思路
     * 1.定义虚拟头节点;
     * 2.迭代比较l1和l2的大小，拼接节点，注意拼接后需要移动pre的指针向后；
     */
    public ListNode solution2(ListNode l1, ListNode l2) {
        ListNode hair = new ListNode(0);
        ListNode pre = hair;
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                pre.next = l1;
                l1 = l1.next;
            } else {
                pre.next = l2;
                l2 = l2.next;
            }
            pre = pre.next;     // 移动当前指针
        }
        pre.next = l1 != null ? l1 : l2;
        return hair.next;
    }

    public ListNode solution0(ListNode l1, ListNode l2) {
        ListNode hair = new ListNode();
        ListNode pre = hair;
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                pre.next = l1;
                l1 = l1.next;
            } else {
                pre.next = l2;
                l2 = l2.next;
            }
            pre = pre.next;
        }
        pre.next = l1 != null ? l1 : l2;
        return hair.next;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
