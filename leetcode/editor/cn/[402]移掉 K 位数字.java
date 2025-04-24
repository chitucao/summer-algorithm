//给你一个以字符串表示的非负整数 num 和一个整数 k ，移除这个数中的 k 位数字，使得剩下的数字最小。请你以字符串形式返回这个最小的数字。
//
// 示例 1 ：
//
//
//输入：num = "1432219", k = 3
//输出："1219"
//解释：移除掉三个数字 4, 3, 和 2 形成一个新的最小的数字 1219 。
//
//
// 示例 2 ：
//
//
//输入：num = "10200", k = 1
//输出："200"
//解释：移掉首位的 1 剩下的数字为 200. 注意输出不能有任何前导零。
//
//
// 示例 3 ：
//
//
//输入：num = "10", k = 2
//输出："0"
//解释：从原数字移除所有的数字，剩余为空就是 0 。
//
//
//
//
// 提示：
//
//
// 1 <= k <= num.length <= 10⁵
// num 仅由若干位数字（0 - 9）组成
// 除了 0 本身之外，num 不含任何前导零
//
//
// Related Topics 栈 贪心 字符串 单调栈 👍 1010 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.LinkedList;

/**
 * 解法1：贪心（单调栈）
 */
class Solution {
    public String removeKdigits(String num, int k) {
        return solution1(num, k);
    }

    /**
     * 单调栈
     * 时间复杂度 O(n)
     * 空间复杂度 O(k)
     * #思路
     * 从左到右两两比较，如果左边元素大于右边元素则剔除
     */
    public String solution1(String num, int k) {
        int n = num.length();
        LinkedList<Character> queue = new LinkedList<>();

        for (char c : num.toCharArray()) {
            while (!queue.isEmpty() && k > 0 && queue.peekLast() > c) {
                queue.pollLast();
                k--;
            }
            queue.addLast(c);
        }

        // 特殊情况1：还没有剔除完，从末尾剔除
        for (int i = 0; i < k; i++) {
            queue.pollLast();
        }

        // 特殊情况2：前导0
        StringBuilder sb = new StringBuilder();
        boolean leadingZero = true;
        while (!queue.isEmpty()) {
            char c = queue.poll();
            if (leadingZero && c == '0') {
                continue;
            }
            leadingZero = false;
            sb.append(c);
        }
        // 特殊情况3：一个元素都没有，例如10
        return sb.length() == 0 ? "0" : sb.toString();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
