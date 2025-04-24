//给你一个单链表的头节点 head ，请你判断该链表是否为回文链表。如果是，返回 true ；否则，返回 false 。
//
//
//
// 示例 1：
//
//
//输入：head = [1,2,2,1]
//输出：true
//
//
// 示例 2：
//
//
//输入：head = [1,2]
//输出：false
//
//
//
//
// 提示：
//
//
// 链表中节点数目在范围[1, 10⁵] 内
// 0 <= Node.val <= 9
//
//
//
//
// 进阶：你能否用 O(n) 时间复杂度和 O(1) 空间复杂度解决此题？
// Related Topics 栈 递归 链表 双指针 👍 1181 👎 0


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

import java.util.ArrayList;
import java.util.List;

/**
 * 解法1：链表转数组+碰撞双指针
 * 解法2：递归到底+外部指针
 * 解法3：找中间节点+反转比较
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        return solution0(head);
    }

    /**
     * 链表转数组+双指针
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public boolean solution1(ListNode head) {
        ArrayList<ListNode> list = new ArrayList<>();
        while (head != null) {
            list.add(head);
            head = head.next;
        }
        int l = 0;
        int r = list.size() - 1;
        while (l < r) {
            if (list.get(l).val != list.get(r).val) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    /**
     * 递归到底+外部指针
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.定义一个外部指针指向头节点，向后推进；
     * 2.递归调用下一个节点直至到达末尾，递归中该节点从后向前，然后触发比较，同时将外部指针向后推进；
     * #Tip
     * 对比第一种解法，速度更慢，因为有的语言递归可能消耗更多的空间，并且可能会导致栈溢出；
     */
    public ListNode frontNode;

    public boolean solution2(ListNode head) {
        frontNode = head;
        return isReverse(head);
    }

    private boolean isReverse(ListNode listNode) {
        if (listNode != null) {
            if (!isReverse(listNode.next)) {
                return false;
            }
            // 到达这里说明cur已经是链表的最后一个节点
            if (listNode.val != frontNode.val) {
                return false;
            }
            frontNode = frontNode.next;
        }
        return true;
    }

    /**
     * 找中间节点+反转比较
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1.使用快慢指针找到之间节点，反转后半部分和前半部分比较；
     * 2.恢复，将后半部分再次反转接到前半部分；
     * <p>
     * #Tip
     * 奇数大小的中间节点算作前半部分
     */
    public boolean solution3(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }

        // 找到前半部分的尾节点和反转后的后半部分的头节点
        ListNode firstHalfEnd = endOfFirstHalf(head);
        ListNode secondHalfStart = reverseList(firstHalfEnd.next);

        ListNode p1 = head;
        ListNode p2 = secondHalfStart;
        while (p2 != null) {
            if (p1.val != p2.val) {
                return false;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        firstHalfEnd.next = reverseList(secondHalfStart);
        return true;
    }

    private ListNode endOfFirstHalf(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    private ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    ListNode fontNode;

    public boolean solution0(ListNode head) {
        fontNode = head;
        return isReverse0(head);
    }

    private boolean isReverse0(ListNode head) {
        if (head != null) {
            if (!isReverse0(head.next)) {
                return false;
            }
            if (head.val != fontNode.val) {
                return false;
            }
            fontNode = fontNode.next;
        }
        return true;
    }


}
//leetcode submit region end(Prohibit modification and deletion)
