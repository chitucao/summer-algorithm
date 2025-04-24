//给定一个无序的数组 nums，返回 数组在排序之后，相邻元素之间最大的差值 。如果数组元素个数小于 2，则返回 0 。
//
// 您必须编写一个在「线性时间」内运行并使用「线性额外空间」的算法。
//
//
//
// 示例 1:
//
//
//输入: nums = [3,6,9,1]
//输出: 3
//解释: 排序后的数组是 [1,3,6,9], 其中相邻元素 (3,6) 和 (6,9) 之间都存在最大差值 3。
//
// 示例 2:
//
//
//输入: nums = [10]
//输出: 0
//解释: 数组元素个数小于 2，因此返回 0。
//
//
//
// 提示:
//
//
// 1 <= nums.length <= 10⁵
// 0 <= nums[i] <= 10⁹
//
//
// Related Topics 数组 桶排序 基数排序 排序 👍 607 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;

/**
 * 解法1：基数排序
 * 解法2：分桶
 */
class Solution {
    public int maximumGap(int[] nums) {
        return solution2(nums);
    }

    /**
     * 基数排序
     * 时间复杂度 O(nlogE)  E表示log10 of max
     * 空间复杂度 O(n)
     *
     * #思路
     * 计算并记录每个区间的元素数量，从最小位数开始放入桶中
     */
    public int solution1(int[] nums) {
        int n = nums.length;

        if (n < 2) {
            return 0;
        }

        int max = Arrays.stream(nums).max().getAsInt();
        int[] buf = new int[n];
        int exp = 1; // exponential  指数的、幂的

        while (exp <= max) {
            int[] cnt = new int[10];

            for (int i = 0; i < n; i++) {
                int digit = (nums[i] / exp) % 10;
                cnt[digit]++;
            }

            // 这里记录每段的索引
            for (int i = 1; i < 10; i++) {
                cnt[i] += cnt[i - 1];
            }

            // 因为cnt[j] 是减少的，所以保持同一个顺序
            for (int i = n - 1; i >= 0; i--) {
                int digit = (nums[i] / exp) % 10;
                // 注意这里数量转换成索引减去1
                buf[cnt[digit] - 1] = nums[i];
                cnt[digit]--;
            }

            exp *= 10;

            System.arraycopy(buf, 0, nums, 0, n);
        }

        int ans = 0;
        for (int i = 1; i < n; i++) {
            ans = Math.max(ans, nums[i] - nums[i - 1]);
        }
        return ans;
    }

    /**
     * 分桶
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public int solution2(int[] nums) {
        int n = nums.length;

        // 注意排除
        if (n < 2) {
            return 0;
        }

        int max = Arrays.stream(nums).max().getAsInt();
        int min = Arrays.stream(nums).min().getAsInt();

        // 注意这里最小间距为1
        int d = Math.max(1, (max - min) / (n - 1));
        int bucketSzie = (max - min) / d + 1;

        int[][] bucket = new int[bucketSzie][2];
        for (int i = 0; i < bucketSzie; i++) {
            Arrays.fill(bucket[i], -1);
        }

        for (int i = 0; i < n; i++) {
            int num = nums[i];
            // 这里计算放在哪个桶里
            int idx = (num - min) / d;
            if (bucket[idx][0] == -1) {
                bucket[idx][0] = bucket[idx][1] = num;
            } else {
                bucket[idx][0] = Math.min(bucket[idx][0], num);
                bucket[idx][1] = Math.max(bucket[idx][1], num);
            }
        }

        int prev = -1;
        int ans = 0;
        for (int i = 0; i < bucketSzie; i++) {
            if (bucket[i][0] == -1) {
                continue;
            }
            if (prev != -1) {
                ans = Math.max(ans, bucket[i][0] - bucket[prev][1]);
            }
            prev = i;
        }

        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
