//输入一个链表的头节点，从尾到头反过来返回每个节点的值（用数组返回）。
//
//
//
// 示例 1：
//
// 输入：head = [1,3,2]
//输出：[2,3,1]
//
//
//
// 限制：
//
// 0 <= 链表长度 <= 10000
// Related Topics 栈 递归 链表 双指针 👍 243 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;
import java.util.Stack;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode(int x) { val = x; }
 * }
 */

/**
 * 解法1：栈
 * 解法2：递归
 */
class Solution {
    public int[] reversePrint(ListNode head) {
        return solution0(head);
    }

    /**
     * 栈
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public int[] solution1(ListNode head) {
        Stack<Integer> stack = new Stack<>();
        while (head != null) {
            stack.push(head.val);
            head = head.next;
        }
        int n = stack.size();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = stack.pop();
        }
        return arr;
    }

    /**
     * 递归
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    List<Integer> list = new ArrayList<>();

    public int[] solution2(ListNode head) {
        recur(head);
        int n = list.size();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = list.get(i);
        }
        return arr;
    }

    // 这里的意思是先加入head.next的所有后面元素，然后再加入当前元素
    private void recur(ListNode head) {
        if (head == null) {
            return;
        }
        recur(head.next);
        list.add(head.val);
    }

    public int[] solution0(ListNode head) {
        recur0(head);
        int n = list.size();
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = list.get(i);
        }
        return res;
    }

    private void recur0(ListNode head) {
        if (head == null) {
            return;
        }
        recur0(head.next);
        list.add(head.val);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
