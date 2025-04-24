//给你链表的头结点 head ，请将其按 升序 排列并返回 排序后的链表 。
//
//
//
//
//
//
// 示例 1：
//
//
//输入：head = [4,2,1,3]
//输出：[1,2,3,4]
//
//
// 示例 2：
//
//
//输入：head = [-1,5,3,4,0]
//输出：[-1,0,3,4,5]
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
// 链表中节点的数目在范围 [0, 5 * 10⁴] 内
// -10⁵ <= Node.val <= 10⁵
//
//
//
//
// 进阶：你可以在 O(n log n) 时间复杂度和常数级空间复杂度下，对链表进行排序吗？
// Related Topics 链表 双指针 分治 排序 归并排序 👍 1457 👎 0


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
 * 解法1：归并排序 自顶向下
 * 解法2：归并排序 自底向上遍历
 * 解法3：快速排序
 * 解法4：插入排序
 */
class Solution {
    public ListNode sortList(ListNode head) {
        return solution0(head);
    }

    /**
     * 归并排序 自顶向下
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(log(n))  栈空间的复杂度
     * <p>
     * #思路
     * 1、快慢指针找中间节点；
     * 2、每一轮归并的边界用head和tail表示，一开始tail为null，并的过程中是head,mid和mid,tail
     */
    public ListNode solution1(ListNode head) {
        return sort(head, null);
    }

    // 这里的tail 是虚拟尾节点
    private ListNode sort(ListNode head, ListNode tail) {
        // 特殊情况，链表为空
        if (head == null) {
            return head;
        }

        // 链表中只有一个节点
        if (head.next == tail) {
            head.next = null;
            return head;
        }

        // 找到中间节点，注意这里和重排链表解法的区别
        ListNode fast = head;
        ListNode slow = head;
        while (fast != tail) {
            fast = fast.next;
            slow = slow.next;

            if (fast != tail) {    // 防止越界末尾
                fast = fast.next;
            }
        }
        ListNode mid = slow;

        // 先递归子层
        ListNode left = sort(head, mid);
        ListNode right = sort(mid, tail);
        // 后具体合并
        return mergeTwoSortedListNode(left, right);
    }

    /**
     * 归并排序 自底向上
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(1)
     * #思路
     * 1.定义虚拟头节点
     * 2.基于原始链表，依次排序1、2、4、8的长度，能够节省空间；
     * 3.需要考虑最后链表长度不满足2的幂次的情况（同时满足长度和结尾不能为null）；
     * 4.合并时需要注意断开和原始链表的连接和之后的重新连接；
     */
    public ListNode solution2(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        // 获取总长度
        int len = 0;
        ListNode temp = head;
        while (temp != null) {
            temp = temp.next;
            len++;
        }

        ListNode hair = new ListNode(0, head);
        for (int subLen = 1; subLen < len; subLen <<= 1) {
            ListNode pre = hair;
            ListNode cur = pre.next;    // 注意这里head可能会变，所以cur取pre.next

            while (cur != null) {
                // 第一个链表的头节点
                ListNode l1 = cur;
                for (int i = 1; i < subLen && cur.next != null; i++) {
                    cur = cur.next;
                }

                // 第二个链表的头节点
                ListNode l2 = cur.next;
                cur.next = null;    // 注意断开第一个链表的尾部连接


                cur = l2;
                for (int i = 1; i < subLen && cur != null && cur.next != null; i++) {   // 注意这里多出的一个判断cur!=null
                    cur = cur.next;
                }

                // 找到后续需要连接的节点
                ListNode next = null;
                if (cur != null) {      // 注意这里cur可能刚好为null
                    next = cur.next;
                    cur.next = null;    // 注意断开第二个链表的尾部连接
                }

                // 合并两个区间链表
                ListNode merged = mergeTwoSortedListNode(l1, l2);

                // 连接原始链表，并且偏移新的pre位置和cur位置
                pre.next = merged;
                while (pre.next != null) {
                    pre = pre.next;
                }
                cur = next;
            }
        }
        return hair.next;
    }

    public ListNode solution3(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        return quickSort(head);
    }

    private ListNode quickSort(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode lhead = new ListNode(0);
        ListNode mhead = new ListNode(0);
        ListNode rhead = new ListNode(0);

        ListNode left = lhead;
        ListNode mid = mhead;
        ListNode right = rhead;

        ListNode p = head;
        int pivot = p.val;

        while (p != null) {
            if (p.val < pivot) {
                left.next = p;
                left = left.next;
            } else if (p.val == pivot) {
                mid.next = p;
                mid = mid.next;
            } else {
                right.next = p;
                right = right.next;
            }
            p = p.next;
        }

        left.next = null;
        mid.next = null;
        right.next = null;

        lhead.next = quickSort(lhead.next);
        rhead.next = quickSort(rhead.next);

        left = getTail(lhead);
        if (left != null) {
            left.next = mhead.next;
        }

        mid = getTail(mhead);
        if (mid != null) {
            mid.next = rhead.next;
        }
        return lhead.next;
    }

    private ListNode getTail(ListNode head) {
        if (head == null) {
            return head;
        }
        while (head.next != null) {
            head = head.next;
        }
        return head;
    }


    // 合并两个有序链表 迭代 虚拟头节点
    private ListNode mergeTwoSortedListNode(ListNode l1, ListNode l2) {
        ListNode hair = new ListNode(0);
        ListNode pre = hair;
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                pre.next = l1;
                l1 = l1.next;
            } else {
                pre.next = l2;
                l2 = l2.next;
            }
            pre = pre.next;
        }
        pre.next = l1 != null ? l1 : l2;
        return hair.next;
    }

    /**
     * 插入排序
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(1)
     */
    public ListNode solution4(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        // 虚拟头节点
        ListNode hair = new ListNode(0);
        hair.next = head;

        ListNode cur = head.next;   // 第二个
        ListNode lastSorted = head; // 第一个

        while (cur != null) {
            if (cur.val >= lastSorted.val) {
                lastSorted = lastSorted.next;
            } else {
                ListNode pre = hair;

                while (pre.next.val <= cur.val) {
                    pre = pre.next;
                }

                // 这里肯定是在sorted之前插入，所以改变他的next引用没有问题
                // 提前记录cur.next,因为接下来他会改变
                lastSorted.next = cur.next;

                cur.next = pre.next;
                pre.next = cur;
            }

            // 无论怎样，都是lastSorted.next
            cur = lastSorted.next;
        }

        return hair.next;
    }

    public ListNode solution0(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        return mergeSort(head, null);
    }

    private ListNode mergeSort(ListNode head, ListNode tail) {
        if (head == null) {
            return null;
        }
        if (head.next == tail) {
            head.next = null;
            return head;
        }
        ListNode fast = head;
        ListNode slow = head;
        while (fast != tail) {
            fast = fast.next;
            slow = slow.next;
            if (fast != tail) {
                fast = fast.next;
            }
        }
        ListNode mid = slow;
        return mergeTwoSortedListNode(mergeSort(head, mid), mergeSort(mid, tail));
    }

    private ListNode mtsln(ListNode l1, ListNode l2) {
        ListNode hair = new ListNode();
        ListNode pre = hair;
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                pre.next = l1;
                l1 = l1.next;
            } else {
                pre.next = l2;
                l2 = l2.next;
            }
            pre = pre.next;
        }
        pre.next = l1 == null ? l2 : l1;
        return hair.next;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
