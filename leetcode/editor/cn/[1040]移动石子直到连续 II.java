//在一个长度 无限 的数轴上，第 i 颗石子的位置为 stones[i]。如果一颗石子的位置最小/最大，那么该石子被称作 端点石子 。
//
// 每个回合，你可以将一颗端点石子拿起并移动到一个未占用的位置，使得该石子不再是一颗端点石子。
//
// 值得注意的是，如果石子像 stones = [1,2,5] 这样，你将 无法 移动位于位置 5 的端点石子，因为无论将它移动到任何位置（例如 0 或 3）
//，该石子都仍然会是端点石子。
//
// 当你无法进行任何移动时，即，这些石子的位置连续时，游戏结束。
//
// 要使游戏结束，你可以执行的最小和最大移动次数分别是多少？ 以长度为 2 的数组形式返回答案：answer = [minimum_moves,
//maximum_moves] 。
//
//
//
// 示例 1：
//
//
//输入：[7,4,9]
//输出：[1,2]
//解释：
//我们可以移动一次，4 -> 8，游戏结束。
//或者，我们可以移动两次 9 -> 5，4 -> 6，游戏结束。
//
//
// 示例 2：
//
//
//输入：[6,5,4,3,10]
//输出：[2,3]
//解释：
//我们可以移动 3 -> 8，接着是 10 -> 7，游戏结束。
//或者，我们可以移动 3 -> 7, 4 -> 8, 5 -> 9，游戏结束。
//注意，我们无法进行 10 -> 2 这样的移动来结束游戏，因为这是不合要求的移动。
//
//
// 示例 3：
//
//
//输入：[100,101,104,102,103]
//输出：[0,0]
//
//
//
// 提示：
//
//
// 3 <= stones.length <= 10^4
// 1 <= stones[i] <= 10^9
// stones[i] 的值各不相同。
//
//
//
// Related Topics 数组 数学 双指针 排序 👍 72 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.Map;

/**
 * 解法1：滑动窗口
 */
class Solution {
    public int[] numMovesStonesII(int[] stones) {
        return solution1(stones);
    }

    /**
     * 滑动窗口
     * 时间复杂度 O(nlogn) 排序：Onlogn 滑动窗口遍历：n
     * 空间复杂度 O(1)
     */
    public int[] solution1(int[] stones) {
        Arrays.sort(stones);
        int n = stones.length;

        // 最大移动次数（移动左边端点或者右边端点）
        // 所有可用的空间 stones[n-1] - stones[0] + 1 - n
        // 移动两侧减少的空间stones[n-2] - stones[n-1] - 1 或者 stones[1] - stones[0] -1
        int max = Math.max(stones[n - 1] - stones[1] - n + 2, stones[n - 2] - stones[0] - n + 2);

        int minMove = n;
        // 移动右侧扩展
        for (int i = 0, j = 0; j < n; j++) {
            // 窗口大小大于n，左侧收敛
            while (stones[j] - stones[i] + 1 > n) {
                i++;
            }

            // 当前石头个数
            int count = j - i + 1;

            // 特殊情况， n-1个石头连续，最后一个石头不连续，需要移动两步（不能直接将不连续的石头移动过来，因为是端点）
            if (count == n - 1 && stones[j] - stones[i] + 1 == n - 1) {
                minMove = Math.min(minMove, 2);
            } else {
                minMove = Math.min(minMove, n - count);
            }
        }

        return new int[]{minMove, max};

    }
}
//leetcode submit region end(Prohibit modification and deletion)
