//输入两个递增排序的链表，合并这两个链表并使新链表中的节点仍然是递增排序的。 
//
// 示例1： 
//
// 输入：1->2->4, 1->3->4
//输出：1->1->2->3->4->4 
//
// 限制： 
//
// 0 <= 链表长度 <= 1000 
//
// 注意：本题与主站 21 题相同：https://leetcode-cn.com/problems/merge-two-sorted-lists/ 
// Related Topics 递归 链表 👍 217 👎 0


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
 * 解法1：递归双指针
 * 解法2：遍历双指针
 */
class Solution {
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        return solution2(l1, l2);
    }

    /**
     * 递归双指针
     * 时间复杂度 O(m+n)
     * 空间复杂度 O(m+n)
     */
    public ListNode solution1(ListNode l1, ListNode l2) {
        if (l1 == null) {
            return l2;
        }
        if (l2 == null) {
            return l1;
        }
        ListNode head;
        if (l1.val < l2.val) {
            l1.next = solution1(l1.next, l2);
            head = l1;
        } else {
            l2.next = solution1(l1, l2.next);
            head = l2;
        }
        return head;
    }

    /**
     * 遍历双指针
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #Tip
     * 1.这里使用一个虚拟头节点记录刚开始的位置
     */
    public ListNode solution2(ListNode l1, ListNode l2) {
        ListNode hair = new ListNode(0);
        ListNode cur = hair;
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                cur.next = l1;
                l1 = l1.next;
            } else {
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }
        cur.next = l1 != null ? l1 : l2;
        return hair.next;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
