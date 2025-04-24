//给你一个链表数组，每个链表都已经按升序排列。
//
// 请你将所有链表合并到一个升序链表中，返回合并后的链表。
//
//
//
// 示例 1：
//
// 输入：lists = [[1,4,5],[1,3,4],[2,6]]
//输出：[1,1,2,3,4,4,5,6]
//解释：链表数组如下：
//[
//  1->4->5,
//  1->3->4,
//  2->6
//]
//将它们合并到一个有序链表中得到。
//1->1->2->3->4->4->5->6
//
//
// 示例 2：
//
// 输入：lists = []
//输出：[]
//
//
// 示例 3：
//
// 输入：lists = [[]]
//输出：[]
//
//
//
//
// 提示：
//
//
// k == lists.length
// 0 <= k <= 10^4
// 0 <= lists[i].length <= 500
// -10^4 <= lists[i][j] <= 10^4
// lists[i] 按 升序 排列
// lists[i].length 的总和不超过 10^4
//
// Related Topics 链表 分治 堆（优先队列） 归并排序 👍 1611 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.PriorityQueue;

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
 * 解法1：两两合并
 * 解法2：分治
 * 解法3：优先队列
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        return solution0(lists);
    }

    /**
     * 顺序合并
     * 时间复杂度  O(n * k^2)  k表示链表的数量，n表示链表的长度
     * 空间复杂度  O(k * n)  递归所用的栈空间
     * #思路
     * 定义一个临时结果，遍历后将多个链表两合并
     */
    public ListNode solution1(ListNode[] lists) {
        ListNode temp = null;
        for (ListNode listNode : lists) {
            temp = mergeTwoListNodeR(temp, listNode);
        }
        return temp;
    }

    /**
     * 分治合并
     * 时间复杂度  O(n * klogk)  k：链表数量  n：链表长度
     * 空间复杂度  O(logk)       递归所需要的栈空间大小
     * #思路
     * 1.分解成2部分，合并前先合并两个小部分；
     * 2.对两部分应用合并两个有序链表的方法
     */
    public ListNode solution2(ListNode[] lists) {
        return merge(lists, 0, lists.length - 1);
    }

    private ListNode merge(ListNode[] lists, int l, int r) {
        if (l > r) {
            return null;
        }
        if (l == r) {
            return lists[l];
        }
        int mid = l + ((r - l) >> 1);
        return mergeTwoListNodeR(merge(lists, l, mid), merge(lists, mid + 1, r));   // 注意这里是mid和mid+1
    }

    /**
     * 优先队列合并
     * 时间复杂度  O(n * klogk)  k：链表数量（队列大小）  n：链表长度
     * 空间复杂度  O(k)          队列大小
     * #思路
     * 1.小顶堆优先队列，优先队列中存储最小的那个头节点，一个节点出队后将头节点的下一个元素入队；
     */
    public ListNode solution3(ListNode[] lists) {
        // 定义优先队列
        PriorityQueue<Pnode> queue = new PriorityQueue<>();
        for (ListNode listNode : lists) {
            if (listNode != null) {
                queue.offer(new Pnode(listNode));
            }
        }

        // 定义虚拟头节点和尾节点
        ListNode hair = new ListNode(0);
        ListNode pre = hair;

        while (!queue.isEmpty()) {
            Pnode pnode = queue.poll();

            ListNode listNode = pnode.listNode;
            pre.next = listNode;
            pre = pre.next;

            // 继续加入当前链表的下一个头节点
            if (listNode.next != null) {
                queue.offer(new Pnode(listNode.next));
            }
        }
        return hair.next;
    }

    private static class Pnode implements Comparable<Pnode> {

        public ListNode listNode;

        public Pnode(ListNode listNode) {
            this.listNode = listNode;
        }

        @Override
        public int compareTo(Pnode another) {
            return this.listNode.val - another.listNode.val;
        }
    }

    // 合并两个有序链表 递归
    private ListNode mergeTwoListNode(ListNode head1, ListNode head2) {
        if (head1 == null) {
            return head2;
        }
        if (head2 == null) {
            return head1;
        }
        ListNode head;
        if (head1.val < head2.val) {
            head = head1;
            head.next = mergeTwoListNode(head1.next, head2);
        } else {
            head = head2;
            head.next = mergeTwoListNode(head1, head2.next);
        }
        return head;
    }

    // 合并两个有序链表 迭代
    private ListNode mergeTwoListNodeR(ListNode head1, ListNode head2) {
        ListNode hair = new ListNode(0);
        ListNode pre = hair;
        while (head1 != null && head2 != null) {
            if (head1.val < head2.val) {
                pre.next = head1;
                head1 = head1.next;
            } else {
                pre.next = head2;
                head2 = head2.next;
            }
            pre = pre.next;
        }
        pre.next = head1 != null ? head1 : head2;
        return hair.next;
    }

    public ListNode solution0(ListNode[] lists) {
        return mergeSort(lists, 0, lists.length - 1);
    }

    private ListNode mergeSort(ListNode[] lists, int l, int r) {
        if (l > r) {
            return null;
        }
        if (l == r) {
            return lists[l];
        }
        int mid = l + (r - l) / 2;
        return mergeTwoListNode(mergeSort(lists, l, mid), merge(lists, mid + 1, r));
    }

}
//leetcode submit region end(Prohibit modification and deletion)
