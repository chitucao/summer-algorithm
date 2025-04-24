//给你一个正整数数组 arr，考虑所有满足以下条件的二叉树：
//
//
// 每个节点都有 0 个或是 2 个子节点。
// 数组 arr 中的值与树的中序遍历中每个叶节点的值一一对应。
// 每个非叶节点的值等于其左子树和右子树中叶节点的最大值的乘积。
//
//
// 在所有这样的二叉树中，返回每个非叶节点的值的最小可能总和。这个和的值是一个 32 位整数。
//
// 如果一个节点有 0 个子节点，那么该节点为叶节点。
//
//
//
// 示例 1：
//
//
//输入：arr = [6,2,4]
//输出：32
//解释：有两种可能的树，第一种的非叶节点的总和为 36 ，第二种非叶节点的总和为 32 。
//
//
// 示例 2：
//
//
//输入：arr = [4,11]
//输出：44
//
//
//
//
// 提示：
//
//
// 2 <= arr.length <= 40
// 1 <= arr[i] <= 15
// 答案保证是一个 32 位带符号整数，即小于 2³¹ 。
//
//
// Related Topics 栈 贪心 数组 动态规划 单调栈 👍 363 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import java.util.stream.Collectors;

/**
 * 解法1：贪心 e
 * 解法2：单调栈 pf
 * 解法3：动态规划 //todo
 */
class Solution {
    public int mctFromLeafValues(int[] arr) {
        return solution2(arr);
    }

    /**
     * 贪心
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n)
     * #思路
     * 找到最小的数，然后将最小的数和相邻较小的数合并，乘积汇总并将当前最小的数剔除
     */
    public int solution1(int[] arr) {
        List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());

        int ans = 0;
        int maxNum = 16;

        while (list.size() > 1) {
            int minIdx = 0;
            int minNum = maxNum;
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i) < minNum) {
                    minIdx = i;
                    minNum = list.get(i);
                }
            }
            // 边界情况，最左边
            if (minIdx == 0) {
                ans += list.get(minIdx) * list.get(minIdx + 1);
            }
            // 边界情况，最右边
            else if (minIdx == list.size() - 1) {
                ans += list.get(minIdx) * list.get(minIdx - 1);
            } else {
                ans += list.get(minIdx) * Math.min(list.get(minIdx - 1), list.get(minIdx + 1));
            }
            list.remove(minIdx);
        }
        return ans;
    }

    /**
     * 单调栈
     * 时间复杂度 O(n) 最多遍历2n次
     * 空间复杂度 O(n)
     * #思路
     * 遍历当前数组加入栈中，若栈顶元素小于当前元素，则栈顶元素为中间元素，判断中间元素和当前元素还是栈中的下一个元素合并，将乘积合并，并将栈顶元素剔除
     * 注意321的特殊情况，栈顶元素始终大于当前元素，则依次将栈顶和下一个栈元素乘积合并加入，并剔除栈顶
     */
    public int solution2(int[] arr) {
        int ans = 0;
        Stack<Integer> stack = new Stack<>();
        for (int right : arr) {
            // 栈顶小于当前元素加入判断
            while (!stack.isEmpty() && stack.peek() <= right) {
                int mid = stack.pop();
                if (stack.isEmpty() || stack.peek() > right) {
                    ans += mid * right;
                } else {
                    ans += stack.peek() * mid;
                }
            }
            stack.push(right);
        }
        // 321 这种特殊加入的情况
        while (stack.size() >= 2) {
            ans += stack.pop() * stack.peek();
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
