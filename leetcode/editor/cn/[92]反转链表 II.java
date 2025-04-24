//给你单链表的头指针 head 和两个整数 left 和 right ，其中 left <= right 。请你反转从位置 left 到位置 right 的链
//表节点，返回 反转后的链表 。
//
//
// 示例 1：
//
//
//输入：head = [1,2,3,4,5], left = 2, right = 4
//输出：[1,4,3,2,5]
//
//
// 示例 2：
//
//
//输入：head = [5], left = 1, right = 1
//输出：[5]
//
//
//
//
// 提示：
//
//
// 链表中节点数目为 n
// 1 <= n <= 500
// -500 <= Node.val <= 500
// 1 <= left <= right <= n
//
//
//
//
// 进阶： 你可以使用一趟扫描完成反转吗？
// Related Topics 链表 👍 1049 👎 0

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
 * 穿针引线 两次遍历
 * 穿针引线 一次遍历
 */
class Solution {

    public ListNode reverseBetween(ListNode head, int left, int right) {
        return solution0(head, left, right);
    }

    /**
     * 穿针引线 两次遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 0.定义一个虚拟头节点,后续返回这个虚拟头节点的next;
     * 1.找到pre、leftNode、rightNode、succ;
     * 2.断开和原来链表的连接,局部反转;
     * 3.重新连接反转链表和原始链表
     * #Tip
     * 1.这里找到区域链表的头尾节点遍历了一次,反转链表遍历了一次,一共遍历了两次;
     */
    public ListNode solution1(ListNode head, int left, int right) {
        ListNode hair = new ListNode(0);
        hair.next = head;

        ListNode pre = hair; // 前节点
        for (int i = 0; i < left - 1; i++) { // 找链表的第一个节点，需要减去1
            pre = pre.next;
        }

        ListNode leftNode = pre.next; // 反转链表头节点

        ListNode rightNode = leftNode; // 反转链表尾节点
        for (int i = 0; i < right - left; i++) {
            rightNode = rightNode.next;
        }

        ListNode next = rightNode.next; // 后节点

        // 执行局部反转,注意断开连接
        pre.next = null;
        rightNode.next = null;
        reverseNode(leftNode);

        // 重新连接
        pre.next = rightNode;
        leftNode.next = next;

        return hair.next;
    }

    private void reverseNode(ListNode head) {
        ListNode pre = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = pre;
            pre = cur;
            cur = next;
        }
    }

    /**
     * 穿针引线 一次遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 穿针引线步骤
     * 1.记录next = cur.next;
     * 2.cur.next = next.next;  cur指向下下个元素;
     * 3.next.next = pre.next;  保证next每次位于cur的后一位;
     * 4.pre.next = next        pre连接的下一个节点每次向后偏移一位;
     */
    public ListNode solution2(ListNode head, int left, int right) {
        ListNode hair = new ListNode(0);
        hair.next = head;

        ListNode pre = hair;

        // 找到前一个节点，注意这里的left和right指的是第几个，所以需要减去1
        for (int i = 0; i < left - 1; i++) {
            pre = pre.next;
        }

        // 对right-left个节点进行串针引线
        ListNode cur = pre.next;
        ListNode next;
        for (int i = 0; i < right - left; i++) { // 这里只需要调整r-l个就可以了
            next = cur.next;
            cur.next = next.next;
            next.next = pre.next;
            pre.next = next;
        }
        return hair.next;
    }

    public ListNode solution0(ListNode head, int left, int right) {
        //        ListNode hair = new ListNode();
        //        hair.next = head;
        //        ListNode pre = hair;
        //
        //        for (int i = 0; i < left - 1; i++) {
        //            pre = pre.next;
        //        }
        //
        //        ListNode cur = pre.next;
        //        ListNode next;
        //        for (int i = 0; i < right - left; i++) {
        //            next = cur.next;
        //            cur.next = next.next;
        //            next.next = pre.next;
        //            pre.next = next;
        //        }
        //
        //        return hair.next;

        ListNode hair = new ListNode();
        hair.next = head;

        ListNode pre = hair;
        for (int i = 0; i < left - 1; i++) {
            pre = pre.next;
        }

        ListNode cur = pre.next;
        ListNode next;
        for (int i = 0; i < right-left; i++) {
            next = cur.next;
            cur.next = next.next;
            next.next = pre.next;
            pre.next = next;
        }

        return hair.next;


    }
}
//leetcode submit region end(Prohibit modification and deletion)
