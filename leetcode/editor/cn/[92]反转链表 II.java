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
 * 92. 反转链表 II
 *
 * 解法对比：
 * ┌────────────────────┬───────────┬───────────┬──────────────────────────────┐
 * │ 解法 │ 时间复杂度 │ 空间复杂度 │ 特点 │
 * ├────────────────────┼───────────┼───────────┼──────────────────────────────┤
 * │ 穿针引线(两次遍历) │ O(n) │ O(1) │ 思路直观，先定位再反转再拼接 │
 * │ 穿针引线(一次遍历) │ O(n) │ O(1) │ 头插法，一趟扫描完成 ★ │
 * └────────────────────┴───────────┴───────────┴──────────────────────────────┘
 */
class Solution {

    public ListNode reverseBetween(ListNode head, int left, int right) {
        return solution0(head, left, right);
    }

    /**
     * 穿针引线 — 两次遍历
     *
     * 【解题思路】
     * 将问题拆分为三步：定位 → 反转 → 拼接。
     * 第一次遍历定位 left 和 right 节点及其前驱/后继，
     * 断开子链表后用经典反转手法翻转，最后将反转后的子链表接回原链表。
     * 使用虚拟头节点 hair 统一处理 left=1（头节点参与反转）的边界情况。
     *
     * 【复杂度分析】
     * 时间复杂度：O(n) —— 最多遍历链表两次（定位 + 反转）
     * 空间复杂度：O(1) —— 仅使用常数指针变量
     *
     * 【示例推演】 head = [1,2,3,4,5], left = 2, right = 4
     *
     * 初始状态：
     * hair → 1 → 2 → 3 → 4 → 5 → null
     *
     * 第1步：定位 pre=1, leftNode=2, rightNode=4, next=5
     * hair → 1 2 → 3 → 4 5 → null
     * pre left right next
     *
     * 第2步：断开连接，对 [2→3→4] 执行经典反转
     * hair → 1 4 → 3 → 2 5 → null
     * pre right left next
     *
     * 第3步：重新拼接 pre→rightNode, leftNode→next
     * hair → 1 → 4 → 3 → 2 → 5 → null
     *
     * 返回 hair.next = [1,4,3,2,5] ✓
     */
    public ListNode solution1(ListNode head, int left, int right) {
        ListNode hair = new ListNode(0);
        hair.next = head;

        // ★ 第1步：定位反转区间的前驱节点 pre
        ListNode pre = hair;
        for (int i = 0; i < left - 1; i++) {
            pre = pre.next;
        }

        ListNode leftNode = pre.next; // 反转区间的起始节点

        ListNode rightNode = leftNode; // 反转区间的终止节点
        for (int i = 0; i < right - left; i++) {
            rightNode = rightNode.next;
        }

        ListNode next = rightNode.next; // 反转区间的后继节点

        // ★ 第2步：断开连接，隔离出待反转子链表
        pre.next = null;
        rightNode.next = null;
        reverseNode(leftNode);

        // ★ 第3步：反转后 rightNode 变头、leftNode 变尾，重新拼接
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
     * 穿针引线 — 一次遍历（头插法）
     *
     * 【解题思路】
     * 不切断链表，而是通过「头插法」在一趟遍历中完成反转。
     * 固定 pre（反转区间的前驱）和 cur（始终指向反转区间的第一个节点），
     * 每轮将 cur 后面的节点 next「摘出」并插到 pre 之后，
     * 循环 right-left 次后，区间内节点自然逆序。
     *
     * 【复杂度分析】
     * 时间复杂度：O(n) —— 一趟遍历，最多走 right 步
     * 空间复杂度：O(1) —— 仅使用常数指针变量
     *
     * 【示例推演】 head = [1,2,3,4,5], left = 2, right = 4
     *
     * 初始状态：定位 pre=1, cur=2
     * hair → 1 → 2 → 3 → 4 → 5 → null
     * pre cur
     *
     * 第1轮：摘出 next=3，插到 pre 后面
     * ① cur.next = next.next 2 → 4
     * ② next.next = pre.next 3 → 2
     * ③ pre.next = next 1 → 3
     * hair → 1 → 3 → 2 → 4 → 5 → null
     * pre cur
     *
     * 第2轮：摘出 next=4，插到 pre 后面
     * ① cur.next = next.next 2 → 5
     * ② next.next = pre.next 4 → 3
     * ③ pre.next = next 1 → 4
     * hair → 1 → 4 → 3 → 2 → 5 → null
     * pre cur
     *
     * 返回 hair.next = [1,4,3,2,5] ✓
     */
    public ListNode solution2(ListNode head, int left, int right) {
        ListNode hair = new ListNode(0);
        hair.next = head;

        // ★ 定位 pre：反转区间的前驱节点
        ListNode pre = hair;
        for (int i = 0; i < left - 1; i++) {
            pre = pre.next;
        }

        // ★ 头插法：每轮将 cur 的后继摘出，插到 pre 之后
        ListNode cur = pre.next; // cur 始终不动，逐渐变为区间尾部
        ListNode next; // 注意这里next都需要按照cur去重新定位，所以不能写死，实际上还是按照cur来向后推进的
        for (int i = 0; i < right - left; i++) {
            next = cur.next; // 摘出 cur 的后继
            cur.next = next.next; // cur 跳过 next，指向下下个
            next.next = pre.next; // next 插到 pre 之后（当前区间头部之前）
            pre.next = next; // pre 指向新的区间头部
        }
        return hair.next;
    }

    public ListNode solution0(ListNode head, int left, int right) {
        // // ListNode hair = new ListNode();
        // // hair.next = head;
        // // ListNode pre = hair;
        // //
        // // for (int i = 0; i < left - 1; i++) {
        // // pre = pre.next;
        // // }
        // //
        // // ListNode cur = pre.next;
        // // ListNode next;
        // // for (int i = 0; i < right - left; i++) {
        // // next = cur.next;
        // // cur.next = next.next;
        // // next.next = pre.next;
        // // pre.next = next;
        // // }
        // //
        // // return hair.next;
        //
        // ListNode hair = new ListNode();
        // hair.next = head;
        //
        // ListNode pre = hair;
        // for (int i = 0; i < left - 1; i++) {
        // pre = pre.next;
        // }
        //
        // ListNode cur = pre.next;
        // ListNode next;
        // for (int i = 0; i < right-left; i++) {
        // next = cur.next;
        // cur.next = next.next;
        // next.next = pre.next;
        // pre.next = next;
        // }
        //
        // return hair.next;

        // ListNode hair = new ListNode(0, head);
        // ListNode pre = hair;
        // for (int i = 0; i < left - 1; i++) {
        // pre = pre.next;
        // }

        // ListNode cur = pre.next;
        // ListNode next;

        // for (int i = 0; i < right - left; i++) {
        // next = cur.next;
        // cur.next = next.next;
        // next.next = pre.next;
        // pre.next = next;
        // }
        // return hair.next;

        ListNode hair = new ListNode(0, head);
        ListNode pre = hair;
        for (int i = 0; i < left - 1; i++) {
            pre = pre.next;
        }
        ListNode leftNode = pre.next;

        ListNode rightNode = leftNode;
        for (int i = 0; i < right - left; i++) {
            rightNode = rightNode.next;
        }
        ListNode next = rightNode.next;

        pre.next = null;
        rightNode.next = null;
        reverseNode0(leftNode);

        pre.next = rightNode;
        leftNode.next = next;

        return hair.next;
    }

    private void reverseNode0(ListNode head) {
        ListNode pre = null;
        ListNode cur = head;

        while (cur != null) {
            ListNode next = cur.next;
            cur.next = pre;

            pre = cur;
            cur = next;
        }

//        return pre;
    }
}
// leetcode submit region end(Prohibit modification and deletion)
