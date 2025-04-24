//给定一个链表，判断链表中是否有环。
//
// 如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。 为了表示给定链表中的环，我们使用整数 pos 来表示链表尾连接到链表中的
//位置（索引从 0 开始）。 如果 pos 是 -1，则在该链表中没有环。注意：pos 不作为参数进行传递，仅仅是为了标识链表的实际情况。
//
// 如果链表中存在环，则返回 true 。 否则，返回 false 。
//
//
//
// 进阶：
//
// 你能用 O(1)（即，常量）内存解决此问题吗？
//
//
//
// 示例 1：
//
//
//
// 输入：head = [3,2,0,-4], pos = 1
//输出：true
//解释：链表中有一个环，其尾部连接到第二个节点。
//
//
// 示例 2：
//
//
//
// 输入：head = [1,2], pos = 0
//输出：true
//解释：链表中有一个环，其尾部连接到第一个节点。
//
//
// 示例 3：
//
//
//
// 输入：head = [1], pos = -1
//输出：false
//解释：链表中没有环。
//
//
//
//
// 提示：
//
//
// 链表中节点的数目范围是 [0, 10⁴]
// -10⁵ <= Node.val <= 10⁵
// pos 为 -1 或者链表中的一个 有效索引 。
//
// Related Topics 哈希表 链表 双指针 👍 1232 👎 0


//leetcode submit region begin(Prohibit modification and deletion)


import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.HashMap;


//class ListNode {
//    int val;
//    ListNode next;
//
//    ListNode(int x) {
//        val = x;
//        next = null;
//    }
//}


/**
 * 解法1：哈希集合
 * 解法2：快慢指针 不同起点
 * 解法3：快慢指针 相同起点
 * <p>
 * Q：快慢指针为什么一定会相遇
 * 答：因为当快指针出现在慢指针后面之后，每一次快指针往前走两步、慢指针往前走一步，相当于快指针和慢指针之间的相对距离减少1步。
 * 当快指针刚刚绕到慢指针后面时，快指针离慢指针有 n 步。
 * 那么，对于接下来的每一次快指针往前走两步、慢指针往前走一步，快指针和慢指针之间的距离由 n 步变成 n-1 步、由 n-1 步
 * 变成 n-2 步、……、由 3 步变成 2 步、由 2 步变成 1 步、由 1 步变成 0 步。最终相遇。
 */
public class Solution {

    public boolean hasCycle(ListNode head) {
        return solution0(head);
    }

    /**
     * 哈希表
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public boolean solution1(ListNode head) {
        if (head == null) {
            return false;
        }
        HashSet<ListNode> hashSet = new HashSet<>();
        ListNode cur = head;
        while (cur.next != null) {  // 这里用cur.next判断可以少一步，表示统计到最后一个链表元素
            if (!hashSet.add(cur)) {
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    /**
     * 快慢指针（不同起点）
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 这里循环的条件是快慢指针是否相等，为了使循环开始执行下去，开始时两个位置得不同；
     * 可以假设前面有个虚拟节点，快指针走了两步到head.next，慢指针走一步到head；
     * 也可以使用do while
     */
    public boolean solution2(ListNode head) {
        if (head == null) {
            return false;
        }

        ListNode fast = head.next;
        ListNode slow = head;

        while (fast != slow) {
            // 注意前置
            if (fast == null || fast.next == null) {
                return false;
            }
            fast = fast.next.next;
            slow = slow.next;
        }
        return true;
    }

    /**
     * 快慢指针（同一起点）
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 龟兔赛跑，快指针会逐渐追上慢指针
     */
    public boolean solution3(ListNode head) {
        if (head == null) {
            return false;
        }

        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            // 注意两种情况，快指针到达末尾或者快慢指针相交
            // 注意这个要放在后面，因为一开始是在相同的位置
            if (fast == slow) {
                return true;
            }
        }
        return false;
    }


    // long time no see
    public boolean solution0(ListNode head) {
        if (head == null) {
            return false;
        }
//        ListNode fast = head.next;
//        ListNode slow = head;
//        while (fast != slow) {
//            if (fast == null || fast.next == null) {
//                return false;
//            }
//            fast = fast.next.next;
//            slow = slow.next;
//        }
//        return true;

        ListNode fast = head;
        ListNode slow = head;
        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (fast == slow) {
                return true;
            }
        }
        return false;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
