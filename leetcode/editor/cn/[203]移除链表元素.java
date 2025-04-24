//给你一个链表的头节点 head 和一个整数 val ，请你删除链表中所有满足 Node.val == val 的节点，并返回 新的头节点 。
// 
//
// 示例 1： 
//
// 
//输入：head = [1,2,6,3,4,5,6], val = 6
//输出：[1,2,3,4,5]
// 
//
// 示例 2： 
//
// 
//输入：head = [], val = 1
//输出：[]
// 
//
// 示例 3： 
//
// 
//输入：head = [7,7,7,7], val = 7
//输出：[]
// 
//
// 
//
// 提示： 
//
// 
// 列表中的节点数目在范围 [0, 10⁴] 内 
// 1 <= Node.val <= 50 
// 0 <= val <= 50 
// 
// Related Topics 递归 链表 👍 696 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.time.Period;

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
 * 解法1：遍历无头节点
 * 解法2：遍历虚拟头节点
 * 解法3：递归
 */
class Solution {
    public ListNode removeElements(ListNode head, int val) {
        return solution0(head, val);
    }

    public ListNode solution1(ListNode head, int val) {
        while (head != null && head.val == val) {
            ListNode delNode = head;
            head = head.next;
            delNode.next = null;
        }

        if (head == null) {
            return head;
        }

        ListNode prev = head;
        while (prev.next != null) {
            if (prev.next.val == val) {
                ListNode delNode = prev.next;
                prev.next = delNode.next;
                delNode.next = null;
            } else {
                prev = prev.next;
            }
        }
        return head;
    }

    // 省去GC
    public ListNode solution2(ListNode head, int val) {
        while (head != null && head.val == val) {
            head = head.next;
        }

        if (head == null) {
            return head;
        }

        ListNode prev = head;
        while (prev.next != null) {
            if (prev.next.val == val) {
                prev.next = prev.next.next;
            } else {
                prev = prev.next;
            }
        }
        return head;
    }

    // 使用虚拟头节点
    public ListNode solution3(ListNode head, int val) {
        ListNode dummyhead = new ListNode(-1);
        dummyhead.next = head;

        ListNode prev = dummyhead;
        while (prev.next != null) {
            if (prev.next.val == val) {
                prev.next = prev.next.next;
            } else {
                prev = prev.next;
            }
        }
        return dummyhead.next;
    }

    // 递归方法
    public ListNode solution4(ListNode head, int val) {
        if (head == null) {
            return head;
        }
        head.next = solution4(head.next, val);
        return head.val == val ? head.next : head;
    }

    public ListNode solution0(ListNode head, int val) {
//        // 递归，优先写递归逻辑，然后执行当前判断步骤
//        if (head == null) {
//            return head;
//        }
//        head.next = solution0(head.next, val);
//        return head.val == val ? head.next : head;

        // 虚拟头节点
        ListNode hair = new ListNode(0);
        hair.next = head;
        ListNode pre = hair;

        while (pre.next != null) {
            if (pre.next.val == val) {
                pre.next = pre.next.next;
            } else {
                pre = pre.next;
            }
        }

        return hair.next;
    }


}
//leetcode submit region end(Prohibit modification and deletion)
