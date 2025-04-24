//给定单个链表的头 head ，使用 插入排序 对链表进行排序，并返回 排序后链表的头 。 
//
// 插入排序 算法的步骤: 
//
// 
// 插入排序是迭代的，每次只移动一个元素，直到所有元素可以形成一个有序的输出列表。 
// 每次迭代中，插入排序只从输入数据中移除一个待排序的元素，找到它在序列中适当的位置，并将其插入。 
// 重复直到所有输入数据插入完为止。 
// 
//
// 下面是插入排序算法的一个图形示例。部分排序的列表(黑色)最初只包含列表中的第一个元素。每次迭代时，从输入数据中删除一个元素(红色)，并就地插入已排序的列表
//中。 
//
// 对链表进行插入排序。 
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
//输入: head = [4,2,1,3]
//输出: [1,2,3,4] 
//
// 示例 2： 
//
// 
//
// 
//输入: head = [-1,5,3,4,0]
//输出: [-1,0,3,4,5] 
//
// 
//
// 提示： 
//
// 
//
// 
// 列表中的节点数在 [1, 5000]范围内 
// -5000 <= Node.val <= 5000 
// 
// Related Topics 链表 排序 👍 488 👎 0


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
 * 迭代
 */
class Solution {
    public ListNode insertionSortList(ListNode head) {
        return solution1(head);
    }

    /**
     * 迭代
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(1)
     * #思路
     * 1.使用虚拟头节点；
     * 2.和数组不同的是方向，这里是从虚拟头节点从前向后找到插入点；
     */
    public ListNode solution1(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode hair = new ListNode(0);
        hair.next = head;

        ListNode lastSorted = head;
        ListNode cur = head.next;
        while (cur != null) {
            if (cur.val >= lastSorted.val) {  // 当前元素比已排序末尾大，直接后移排序区间末尾
                lastSorted = lastSorted.next;
            } else {
                ListNode pre = hair;

                // 找到小于当前元素的最后一个节点，注意这里是拿pre.next作比较可以拿到pre
                while (pre.next.val <= cur.val) {
                    pre = pre.next;
                }

                // 排序区间和未排序区间的连接
                lastSorted.next = cur.next;

                // 排序区间内的插入
                cur.next = pre.next;
                pre.next = cur;
            }
            cur = lastSorted.next;
        }
        return hair.next;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
