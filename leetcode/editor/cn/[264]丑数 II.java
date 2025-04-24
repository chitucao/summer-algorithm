//给你一个整数 n ，请你找出并返回第 n 个 丑数 。 
//
// 丑数 就是只包含质因数 2、3 和/或 5 的正整数。 
//
// 
//
// 示例 1： 
//
// 
//输入：n = 10
//输出：12
//解释：[1, 2, 3, 4, 5, 6, 8, 9, 10, 12] 是由前 10 个丑数组成的序列。
// 
//
// 示例 2： 
//
// 
//输入：n = 1
//输出：1
//解释：1 通常被视为丑数。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= n <= 1690 
// 
// Related Topics 哈希表 数学 动态规划 堆（优先队列） 👍 845 👎 0


import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Queue;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：优先队列（小顶堆）
 * 解法2：动态规划
 */
class Solution {
    public int nthUglyNumber(int n) {
        return solution2(n);
    }

    /**
     * 优先队列（小顶堆）
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(n)
     * #思路
     * 1.遍历n长度，每次去重后加入 *2、*3、*5的元素；
     * 2.遍历n次后返回poll的元素；
     */
    public int solution1(int n) {
        int[] factors = {2, 3, 5};
        Queue<Long> queue = new PriorityQueue<>();
        HashSet<Long> seen = new HashSet<>();

        queue.add(1L);
        seen.add(1L);

        int ugly = 0;
        for (int i = 0; i < n; i++) {
            long cur = queue.poll();
            ugly = (int) cur;
            for (int j = 0; j < factors.length; j++) {
                long next = factors[j] * cur;   // zhe
                if (seen.add(next)) {   // 注意这里是判断+加入两步逻辑
                    queue.add(next);
                }
            }
        }
        return ugly;
    }

    /**
     * 动态规划
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.定义3个num表示最小的三个数，初始为1，分别乘以对应的因子；
     * 2.dp[i]取三者中最小的，如果遇到重复的，则将对应数的1++；
     */
    public int solution2(int n) {
        int[] dp = new int[n + 1];
        dp[1] = 1;

        int p2 = 1, p3 = 1, p5 = 1;
        for (int i = 2; i <= n; i++) {
            int nums2 = dp[p2] * 2;
            int nums3 = dp[p3] * 3;
            int nums5 = dp[p5] * 5;

            dp[i] = Math.min(Math.min(nums2, nums3), nums5);
            if (dp[i] == nums2) {
                p2++;
            }
            if (dp[i] == nums3) {
                p3++;
            }
            if (dp[i] == nums5) {
                p5++;
            }
        }
        return dp[n];
    }

}
//leetcode submit region end(Prohibit modification and deletion)
