//给定 pushed 和 popped 两个序列，每个序列中的 值都不重复，只有当它们可能是在最初空栈上进行的推入 push 和弹出 pop 操作序列的结果时
//，返回 true；否则，返回 false 。 
//
// 
//
// 示例 1： 
//
// 
//输入：pushed = [1,2,3,4,5], popped = [4,5,3,2,1]
//输出：true
//解释：我们可以按以下顺序执行：
//push(1), push(2), push(3), push(4), pop() -> 4,
//push(5), pop() -> 5, pop() -> 3, pop() -> 2, pop() -> 1
// 
//
// 示例 2： 
//
// 
//输入：pushed = [1,2,3,4,5], popped = [4,3,5,1,2]
//输出：false
//解释：1 不能在 2 之前弹出。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= pushed.length <= 1000 
// 0 <= pushed[i] <= 1000 
// pushed 的所有元素 互不相同 
// popped.length == pushed.length 
// popped 是 pushed 的一个排列 
// 
// Related Topics 栈 数组 模拟 👍 226 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Stack;

/**
 * 解法1：贪心
 */
class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        return solution1(pushed, popped);
    }

    /**
     * 贪心
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 因为元素都不想等，push过程中，发现相同的元素就应该从popped中去掉；
     */
    public boolean solution1(int[] pushed, int[] popped) {
        int len = pushed.length;
        Stack<Integer> stack = new Stack<>();
        int fin = 0;
        for (int e : pushed) {
            stack.push(e);
            while (!stack.isEmpty() && fin < len && stack.peek() == popped[fin]) {
                stack.pop();
                fin++;
            }
        }
        return fin == len;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
