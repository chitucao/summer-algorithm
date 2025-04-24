//给你两个 非空 链表来代表两个非负整数。数字最高位位于链表开始位置。它们的每个节点只存储一位数字。将这两数相加会返回一个新的链表。
//
// 你可以假设除了数字 0 之外，这两个数字都不会以零开头。
//
//
//
// 示例1：
//
//
//
//
//输入：l1 = [7,2,4,3], l2 = [5,6,4]
//输出：[7,8,0,7]
//
//
// 示例2：
//
//
//输入：l1 = [2,4,3], l2 = [5,6,4]
//输出：[8,0,7]
//
//
// 示例3：
//
//
//输入：l1 = [0], l2 = [0]
//输出：[0]
//
//
//
//
// 提示：
//
//
// 链表的长度范围为 [1, 100]
// 0 <= node.val <= 9
// 输入数据保证链表代表的数字无前导 0
//
//
//
//
// 进阶：如果输入链表不能翻转该如何解决？
// Related Topics 栈 链表 数学 👍 491 👎 0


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

import java.util.List;
import java.util.Stack;

/**
 * 解法1：栈
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        return solution0(l1, l2);
    }

    /**
     * 栈
     * 时间复杂度 O(max(m,n))
     * 空间复杂度 O(m+n)
     * #Tip
     * 1.反转操作可以使用栈；
     * 2.可以注意一下最终结果的反转拼接；
     */
    public ListNode solution1(ListNode l1, ListNode l2) {
        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();

        ListNode temp = l1;
        while (temp != null) {
            stack1.push(temp.val);
            temp = temp.next;
        }

        temp = l2;
        while (temp != null) {
            stack2.push(temp.val);
            temp = temp.next;
        }

        int carry = 0;
        ListNode ans = null;
        while (!stack1.isEmpty() || !stack2.isEmpty() || carry != 0) {
            int a = stack1.isEmpty() ? 0 : stack1.pop();
            int b = stack2.isEmpty() ? 0 : stack2.pop();

            int sum = a + b + carry;
            carry = sum / 10;
            sum %= 10;

            ListNode cur = new ListNode(sum);
            cur.next = ans;
            ans = cur;
        }
        return ans;
    }

    public ListNode solution0(ListNode l1, ListNode l2) {
        Stack<Integer> stack1 = new Stack<>();
        while (l1 != null) {
            stack1.push(l1.val);
            l1 = l1.next;
        }
        Stack<Integer> stack2 = new Stack<>();
        while (l2 != null) {
            stack2.push(l2.val);
            l2 = l2.next;
        }

        ListNode ans = null;
        int carry = 0;
        while (!stack1.isEmpty() || !stack2.isEmpty() || carry == 1) {
            int n1 = stack1.isEmpty() ? 0 : stack1.pop();
            int n2 = stack2.isEmpty() ? 0 : stack2.pop();
            int sum = n1 + n2 + carry;
            ListNode cur = new ListNode(sum % 10);
            carry = sum / 10;
            cur.next = ans;
            ans = cur;
        }

        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
