//给定单向链表的头指针和一个要删除的节点的值，定义一个函数删除该节点。 
//
// 返回删除后的链表的头节点。 
//
// 注意：此题对比原题有改动 
//
// 示例 1: 
//
// 输入: head = [4,5,1,9], val = 5
//输出: [4,1,9]
//解释: 给定你链表中值为 5 的第二个节点，那么在调用了你的函数之后，该链表应变为 4 -> 1 -> 9.
// 
//
// 示例 2: 
//
// 输入: head = [4,5,1,9], val = 1
//输出: [4,5,9]
//解释: 给定你链表中值为 1 的第三个节点，那么在调用了你的函数之后，该链表应变为 4 -> 5 -> 9.
// 
//
// 
//
// 说明： 
//
// 
// 题目保证链表中节点的值互不相同 
// 若使用 C 或 C++ 语言，你不需要 free 或 delete 被删除的节点 
// 
// Related Topics 链表 👍 194 👎 0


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
 * 解法1：普通删除
 * 解法2：虚拟头节点
 */
class Solution {
    public ListNode deleteNode(ListNode head, int val) {
        return solution2(head, val);
    }

    /**
     * 普通删除
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #Tip
     * 1.需要考虑待删除节点为头节点的情况；
     */
    public ListNode solution2(ListNode head, int val) {
        if (head == null) {
            return head;
        }
        if (head.val == val) {
            return head.next;
        }

        ListNode prev = head;
        while (prev.next != null) {
            if (prev.next.val == val) {
                break;
            }
            prev = prev.next;
        }
        prev.next = prev.next.next;
        return head;
    }

    /**
     * 虚拟头节点
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public ListNode solution1(ListNode head, int val) {
        if (head == null) {
            return head;
        }
        ListNode hair = new ListNode(0);
        ListNode prev = hair;
        prev.next = head;

        while (prev.next != null) {
            if (prev.next.val == val) {
                break;
            }
            prev = prev.next;
        }

        prev.next = prev.next.next;
        return hair.next;
    }


}
//leetcode submit region end(Prohibit modification and deletion)
