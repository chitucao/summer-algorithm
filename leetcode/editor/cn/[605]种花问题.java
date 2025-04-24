//假设有一个很长的花坛，一部分地块种植了花，另一部分却没有。可是，花不能种植在相邻的地块上，它们会争夺水源，两者都会死去。
//
// 给你一个整数数组 flowerbed 表示花坛，由若干 0 和 1 组成，其中 0 表示没种植花，1 表示种植了花。另有一个数 n ，能否在不打破种植规则
//的情况下种入 n 朵花？能则返回 true ，不能则返回 false 。
//
//
//
// 示例 1：
//
//
//输入：flowerbed = [1,0,0,0,1], n = 1
//输出：true
//
//
// 示例 2：
//
//
//输入：flowerbed = [1,0,0,0,1], n = 2
//输出：false
//
//
//
//
// 提示：
//
//
// 1 <= flowerbed.length <= 2 * 10⁴
// flowerbed[i] 为 0 或 1
// flowerbed 中不存在相邻的两朵花
// 0 <= n <= flowerbed.length
//
//
// Related Topics 贪心 数组 👍 641 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * 解法1：贪心
 */
class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        return solution1(flowerbed, n);
    }

    /**
     * 贪心
     *
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     *
     * #思路
     * 1.三个区间，左边区间、遍历的两朵花中间的区间、右边区间
     * 2.考虑一朵花都没有的情况
     */
    public boolean solution1(int[] flowerbed, int n) {
        int m = flowerbed.length;
        int prev = -1;
        int count = 0;

        for (int i = 0; i < m; i++) {
            if (flowerbed[i] == 1) {
                if (prev == -1) {
                    // 最左边的数量
                    count += i / 2;
                } else {
                    // 两个区间中间的数量
                    count += (i - prev - 2) / 2;
                }
                prev = i;
            }
        }
        if (prev == -1) {
            // 整个区间都没有种花
            count += (m + 1) / 2;
        } else {
            // 右边区间的数量
            count += (m - prev - 1) / 2;
        }
        return count >= n;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
