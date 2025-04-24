//定义一个函数，输入一个链表的头节点，反转该链表并输出反转后链表的头节点。 
//
// 
//
// 示例: 
//
// 输入: 1->2->3->4->5->NULL
//输出: 5->4->3->2->1->NULL 
//
// 
//
// 限制： 
//
// 0 <= 节点个数 <= 5000 
//
// 
//
// 注意：本题与主站 206 题相同：https://leetcode-cn.com/problems/reverse-linked-list/ 
// Related Topics 递归 链表 👍 378 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode(int x) { val = x; }
 * }
 */

/**
 * 解法1：递归
 * 解法2：滚动指针
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        return solution2(head);
    }

    /**
     * 递归
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.翻转当前元素前先翻转后面的元素，然后更新当前元素的节点关系；
     */
    public ListNode solution1(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode next = head.next;
        ListNode newHead = solution1(head.next);
        next.next = head;
        head.next = null;
        return newHead;
    }

    /**
     * 滚动指针
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public ListNode solution2(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        // 注意这里pre是可以为null的
        ListNode pre = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            // 翻转关系
            cur.next = pre;

            // 移动指针
            pre = cur;
            cur = next;
        }
        return pre;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
