//给你一个链表，删除链表的倒数第 n 个结点，并且返回链表的头结点。
//
// 进阶：你能尝试使用一趟扫描实现吗？
//
//
//
// 示例 1：
//
//
//输入：head = [1,2,3,4,5], n = 2
//输出：[1,2,3,5]
//
//
// 示例 2：
//
//
//输入：head = [1], n = 1
//输出：[]
//
//
// 示例 3：
//
//
//输入：head = [1,2], n = 1
//输出：[1]
//
//
//
//
// 提示：
//
//
// 链表中结点的数目为 sz
// 1 <= sz <= 30
// 0 <= Node.val <= 100
// 1 <= n <= sz
//
// Related Topics 链表 双指针 👍 1617 👎 0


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


import java.util.HashSet;
import java.util.List;

/**
 * 解法1：两次遍历
 * 解法2：快慢指针
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        return solution0(head, n);
    }

    /**
     * 两次遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 1.虚拟头节点；
     * 2.一次遍历获取总长度；
     * 3.一次遍历找到链表的前一个节点；
     * 边界：hair头节点，len-n
     */
    public ListNode solution1(ListNode head, int n) {
        ListNode hair = new ListNode(0);
        hair.next = head;

        // 计算链表的长度
        int len = 0;
        ListNode temp = head;
        while (temp != null) {
            len++;
            temp = temp.next;
        }

        // 只有一个几点代表只能删除当前节点，然后返回null
        if (len == 1) {
            return null;
        }

        // 得到待删除的那个节点前一个节点
        ListNode pre = hair;
        for (int i = 0; i < len - n; i++) {
            pre = pre.next;
        }

        pre.next = pre.next.next;
        return hair.next;
    }

    /**
     * 快慢指针
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 1.注意可能会待删除节点正好为第一个节点的情况，这个时候fast==null;
     * 2.找pre节点的过程中，注意是比较fast指针的next而不是fast指针本身，这样可以少走一步从而找到pre节点；
     */
    // 双指针，先让一个节点先移动n步，然后再移动另外一个节点
    // 这里需要注意第一个节点移动完后可能正好到最后一个节点之后（此时为null），这时说明要删除的是第一个节点，所以直接返回head.next
    public ListNode solution2(ListNode head, int n) {
        ListNode fast = head;
        ListNode pre = head;

        // 先让一个节点移动n步
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // 删除第一个节点的情况
        if (fast == null) {
            return head.next;
        }

        // 注意这里是判断fast的next节点，少走了一步，可以找到待删除节点的前一个节点
        while (fast.next != null) {
            fast = fast.next;
            pre = pre.next;
        }
        pre.next = pre.next.next;
        return head;
    }

    public ListNode solution0(ListNode head, int n) {
        if (head == null) {
            return head;
        }
        ListNode fast = head;
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }
        if (fast == null) {
            return head.next;
        }

        ListNode pre = head;
        while (fast.next != null){
            fast = fast.next;
            pre = pre.next;
        }

        pre.next = pre.next.next;

        return head;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
