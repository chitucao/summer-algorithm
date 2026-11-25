//给定一个链表的头节点 head ，返回链表开始入环的第一个节点。 如果链表无环，则返回 null。
//
// 如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。 为了表示给定链表中的环，评测系统内部使用整数 pos 来表示链表尾连接到
//链表中的位置（索引从 0 开始）。如果 pos 是 -1，则在该链表中没有环。注意：pos 不作为参数进行传递，仅仅是为了标识链表的实际情况。
//
// 不允许修改 链表。
//
//
//
//
//
//
// 示例 1：
//
//
//
//
//输入：head = [3,2,0,-4], pos = 1
//输出：返回索引为 1 的链表节点
//解释：链表中有一个环，其尾部连接到第二个节点。
//
//
// 示例 2：
//
//
//
//
//输入：head = [1,2], pos = 0
//输出：返回索引为 0 的链表节点
//解释：链表中有一个环，其尾部连接到第一个节点。
//
//
// 示例 3：
//
//
//
//
//输入：head = [1], pos = -1
//输出：返回 null
//解释：链表中没有环。
//
//
//
//
// 提示：
//
//
// 链表中节点的数目范围在范围 [0, 10⁴] 内
// -10⁵ <= Node.val <= 10⁵
// pos 的值为 -1 或者链表中的一个有效索引
//
//
//
//
// 进阶：你是否可以使用 O(1) 空间解决此题？
// Related Topics 哈希表 链表 双指针 👍 1364 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.HashSet;

/**
 * Definition for singly-linked list.
 * class ListNode {
 * int val;
 * ListNode next;
 * ListNode(int x) {
 * val = x;
 * next = null;
 * }
 * }
 */

/**
 * 解法1：哈希集合
 * 解法2：双指针 相同起点
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        return solution0(head);
    }

    /**
     * 哈希集合
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public ListNode solution1(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }

        HashSet<ListNode> set = new HashSet<>();

        ListNode cur = head;
        while (cur != null) {
            if (!set.add(cur)) {
                return cur;
            }
            cur = cur.next;
        }
        return null;
    }

    /**
     * 快慢指针 相同起点
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * a：环点
     * b：交点
     * c:环中剩下交点到环点的距离
     * --
     * 1.相遇时快指针走的距离  a+n(b+c)+b=a+(n+1)b+nc
     * 2.相遇时快指针是慢指针走的两倍  a+(n+1)b+nc=2(a+b) => a=c+(n-1)(b+c)；
     * 3.再额外使用一个指针 ptr。起始，它指向链表头部；随后，它和 slow 每次向后移动一个位置。最终，它们会在入环点相遇；
     */
    public ListNode solution2(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }

        // 同一起点是为了相遇之后能够继续循环下去
        ListNode fast = head;
        ListNode slow = head;

        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (fast == slow) {
                ListNode ptr = head;
                while (ptr != slow) {
                    ptr = ptr.next;
                    slow = slow.next;
                }
                return ptr;
            }
        }
        return null;

        //        while (true) {
        //            if (fast == null || fast.next == null) {
        //                return null;
        //            }
        //            fast = fast.next.next;
        //            slow = slow.next;
        //            if (fast == slow) {
        //                break;
        //            }
        //        }
        //        ListNode ptr = head;
        //        while (ptr != slow) {
        //            ptr = ptr.next;
        //            slow = slow.next;
        //        }
        //        return ptr;
    }

    public ListNode solution0(ListNode head) {
        //        if (head == null || head.next == null) {
        //            return null;
        //        }
        //        ListNode fast = head;
        //        ListNode slow = head;
        //        while (fast.next != null && fast.next.next != null) {
        //            fast = fast.next.next;
        //            slow = slow.next;
        //            if (fast == slow) {
        //                ListNode ptr = head;
        //                while (ptr != slow) {
        //                    ptr = ptr.next;
        //                    slow = slow.next;
        //                }
        //                return ptr;
        //            }
        //        }
        //        return null;
        //    }

        if (head == null || head.next == null) {
            return null;
        }

        HashSet<ListNode> set = new HashSet();
        ListNode cur = head;
        while (cur != null) {
            if (!set.add(cur)) {
                return cur;
            }
            cur = cur.next;
        }
        return null;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
