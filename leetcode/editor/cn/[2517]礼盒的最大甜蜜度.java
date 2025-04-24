//给你一个正整数数组 price ，其中 price[i] 表示第 i 类糖果的价格，另给你一个正整数 k 。
//
// 商店组合 k 类 不同 糖果打包成礼盒出售。礼盒的 甜蜜度 是礼盒中任意两种糖果 价格 绝对差的最小值。
//
// 返回礼盒的 最大 甜蜜度。
//
//
//
// 示例 1：
//
//
//输入：price = [13,5,1,8,21,2], k = 3
//输出：8
//解释：选出价格分别为 [13,5,21] 的三类糖果。
//礼盒的甜蜜度为 min(|13 - 5|, |13 - 21|, |5 - 21|) = min(8, 8, 16) = 8 。
//可以证明能够取得的最大甜蜜度就是 8 。
//
//
// 示例 2：
//
//
//输入：price = [1,3,1], k = 2
//输出：2
//解释：选出价格分别为 [1,3] 的两类糖果。
//礼盒的甜蜜度为 min(|1 - 3|) = min(2) = 2 。
//可以证明能够取得的最大甜蜜度就是 2 。
//
//
// 示例 3：
//
//
//输入：price = [7,7,7,7], k = 2
//输出：0
//解释：从现有的糖果中任选两类糖果，甜蜜度都会是 0 。
//
//
//
//
// 提示：
//
//
// 1 <= price.length <= 10⁵
// 1 <= price[i] <= 10⁹
// 2 <= k <= price.length
//
//
// Related Topics 数组 二分查找 排序 👍 112 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;

/**
 * 解法1：贪心+二分查找
 */
class Solution {
    public int maximumTastiness(int[] price, int k) {
        return solution1(price, k);
    }

    /**
     * 贪心+二分查找
     * 时间复杂度 O(nlogn + nlogc) 排序+二分*遍历
     * 空间复杂度 O(logn) 快排空间
     * #思路
     * 先排序，然后根据首尾元素最大差值/2作为mid进行二分查找判断；
     * 贪心找到第一个大于mid的元素作为pre，继续比较，统计大于mid的个数，根据个数选择下一个二分查找区间；
     */
    public int solution1(int[] price, int k) {
        int n = price.length;
        Arrays.sort(price);
        int left = 0;
        int right = price[n - 1] - price[0];

        while (left < right) {
            int mid = (left + right + 1) / 2;
            if (check(price, k, mid)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    private boolean check(int[] price, int k, int mid) {
        int prev = Integer.MIN_VALUE / 2;
        int cnt = 0;
        for (int cur : price) {
            if (cur - prev >= mid) {
                cnt++;
                prev = cur;
            }
        }
        return cnt >= k;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
