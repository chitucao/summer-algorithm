//给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
//
//
//
//
// 示例 1：
//
//
//输入：head = [1,2,3,4,5]
//输出：[5,4,3,2,1]
//
//
// 示例 2：
//
//
//输入：head = [1,2]
//输出：[2,1]
//
//
// 示例 3：
//
//
//输入：head = []
//输出：[]
//
//
//
//
// 提示：
//
//
// 链表中节点的数目范围是 [0, 5000]
// -5000 <= Node.val <= 5000
//
//
//
//
// 进阶：链表可以选用迭代或递归方式完成反转。你能否用两种方法解决这道题？
//
//
// Related Topics 递归 链表 👍 2034 👎 0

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
 * #206 反转链表
 *
 * 解法对比：
 * ┌──────────┬───────────┬───────────┬──────────────────────────────┐
 * │ 解法 │ 时间复杂度 │ 空间复杂度 │ 特点 │
 * ├──────────┼───────────┼───────────┼──────────────────────────────┤
 * │ 递归 │ O(n) │ O(n) │ 代码简洁，递归栈深度为n │
 * │ 迭代 │ O(n) │ O(1) │ 空间最优，原地反转，适合大链表 │
 * └──────────┴───────────┴───────────┴──────────────────────────────┘
 */
class Solution {

    public ListNode reverseList(ListNode head) {
        return solution0(head);
    }

    /**
     * ★ 解法一：递归
     *
     * 【解题思路】
     * 先递归到链表末尾找到新的头节点，然后在回溯过程中逐层反转指针方向。
     * 核心操作：让当前节点的下一个节点指回自己（next.next = head），
     * 然后断开自己的 next 指针（head.next = null）避免形成环。
     *
     * 【复杂度分析】
     * 时间复杂度：O(n) —— 每个节点被访问一次
     * 空间复杂度：O(n) —— 递归调用栈深度为链表长度
     *
     * 【示例推演】 head = [1,2,3,4,5]
     *
     * ★ 递归展开（向下递）：
     * reverseList(1→2→3→4→5)
     * → reverseList(2→3→4→5)
     * → reverseList(3→4→5)
     * → reverseList(4→5)
     * → reverseList(5) ← 触底！返回 5 作为 newHead
     *
     * ★ 回溯过程（向上归）：
     *
     * 第1层回溯：head=4, next=5
     * 反转前：4 → 5 → null
     * 反转后：4 ← 5 (5.next=4, 4.next=null)
     * newHead=5
     *
     * 第2层回溯：head=3, next=4
     * 反转前：3 → 4 ← 5
     * 反转后：3 ← 4 ← 5 (4.next=3, 3.next=null)
     * newHead=5
     *
     * 第3层回溯：head=2, next=3
     * 反转前：2 → 3 ← 4 ← 5
     * 反转后：2 ← 3 ← 4 ← 5 (3.next=2, 2.next=null)
     * newHead=5
     *
     * 第4层回溯：head=1, next=2
     * 反转前：1 → 2 ← 3 ← 4 ← 5
     * 反转后：1 ← 2 ← 3 ← 4 ← 5 (2.next=1, 1.next=null)
     * null newHead=5
     *
     * 最终结果：5 → 4 → 3 → 2 → 1 → null ✓
     */
    public ListNode solution1(ListNode head) {
        // 边界：空链表或单节点 → 无需反转，同时也是递归触底条件
        if (head == null || head.next == null) {
            return head;
        }

        ListNode next = head.next;
        ListNode newHead = solution1(next); // ★ 递归：next往后的部分已经反转完成

        next.next = head; // ★ 核心：让下一个节点指回自己，实现反转
        head.next = null; // ⚠ 断开原来的正向指针，防止形成环
        return newHead; // newHead 始终是原链表的最后一个节点
    }

    /**
     * ★ 解法二：迭代（双指针）
     *
     * 【解题思路】
     * 使用 pre 和 cur 两个指针从前向后遍历，逐个反转每个节点的 next 指针方向。
     * 每一步的核心操作：先暂存 cur.next，然后让 cur 指向 pre，最后两个指针同步右移。
     * 循环不变量：pre 之前（含pre）的节点已经完成反转。
     *
     * 【复杂度分析】
     * 时间复杂度：O(n) —— 遍历链表一次
     * 空间复杂度：O(1) —— 只使用了 pre/cur/next 三个指针变量
     *
     * 【示例推演】 head = [1,2,3,4,5]
     *
     * 初始状态：
     * null 1 → 2 → 3 → 4 → 5 → null
     * pre cur
     *
     * 第1步：反转节点1，cur.next = pre
     * null ← 1 2 → 3 → 4 → 5 → null
     * pre cur
     *
     * 第2步：反转节点2，cur.next = pre
     * null ← 1 ← 2 3 → 4 → 5 → null
     * pre cur
     *
     * 第3步：反转节点3，cur.next = pre
     * null ← 1 ← 2 ← 3 4 → 5 → null
     * pre cur
     *
     * 第4步：反转节点4，cur.next = pre
     * null ← 1 ← 2 ← 3 ← 4 5 → null
     * pre cur
     *
     * 第5步：反转节点5，cur.next = pre
     * null ← 1 ← 2 ← 3 ← 4 ← 5 null
     * pre cur
     *
     * 循环结束：cur == null，返回 pre ✓
     * 结果：5 → 4 → 3 → 2 → 1 → null
     */
    public ListNode solution2(ListNode head) {
        ListNode pre = null; // 暂存，用于两两改变引用关系
        ListNode cur = head;

        while (cur != null) { // 这里不用next，因为最后一个元素也需要处理

            ListNode next = cur.next; // 暂存下一个位置，为下面改变引用关系作准备
            cur.next = pre; // 反转pre和cur

            // 偏移下一个位置
            pre = cur;
            cur = next;
        }

        // 注意返回pre，因为迭代的退出条件是cur此时为null
        return pre;
    }

    public ListNode solution0(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode pre = null;
        ListNode cur = head;

        while (cur != null) {
            ListNode next = cur.next;
            cur.next = pre;

            pre = cur;
            cur = next;
        }
        return pre;
        // if (head == null || head.next == null) {
        // return head;
        // }
        // // ListNode pre = null;
        // // ListNode cur = head;
        // //
        // // while (cur != null) {
        // // ListNode next = cur.next;
        // // cur.next = pre;
        // //
        // // pre = cur;
        // // cur = next;
        // // }
        // //
        // // return pre;
        //
        // ListNode next = head.next;
        // ListNode newHead = solution0(next);
        //
        // next.next = head;
        // head.next = null;
        //
        // return newHead;
    }
}
// leetcode submit region end(Prohibit modification and deletion)
