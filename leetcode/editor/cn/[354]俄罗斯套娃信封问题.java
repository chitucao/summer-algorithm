//给你一个二维整数数组 envelopes ，其中 envelopes[i] = [wi, hi] ，表示第 i 个信封的宽度和高度。 
//
// 当另一个信封的宽度和高度都比这个信封大的时候，这个信封就可以放进另一个信封里，如同俄罗斯套娃一样。 
//
// 请计算 最多能有多少个 信封能组成一组“俄罗斯套娃”信封（即可以把一个信封放到另一个信封里面）。 
//
// 注意：不允许旋转信封。 
// 
//
// 示例 1： 
//
// 
//输入：envelopes = [[5,4],[6,4],[6,7],[2,3]]
//输出：3
//解释：最多信封的个数为 3, 组合为: [2,3] => [5,4] => [6,7]。 
//
// 示例 2： 
//
// 
//输入：envelopes = [[1,1],[1,1],[1,1]]
//输出：1
// 
//
// 
//
// 提示： 
//
// 
// 1 <= envelopes.length <= 10⁵ 
// envelopes[i].length == 2 
// 1 <= wi, hi <= 10⁵ 
// 
//
// Related Topics 数组 二分查找 动态规划 排序 最长上升子序列 👍 1160 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：排序+最长递增子序列
 */
class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        return solution1(envelopes);
    }

    /**
     * 排序（宽升序、同宽高降序）+ 高度上求最长严格递增子序列
     * 时间复杂度 O(nlogn)
     * 空间复杂度 O(n)
     * #思路
     * 1.排序 宽度升序，高度降序（相同宽度时，保证添加一个元素）
     * 2.求高度的最长递增子序列，用二分法
     *
     */
    public int solution1(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);

        int[] tails = new int[envelopes.length];
        int len = 0;

        // 求高度的最长递增子序列
        for (int[] envelope : envelopes) {
            // 高度
            int height = envelope[1];

            // 当前队列的范围
            int l = 0;
            int r = len; // hi 从 len 开始，而不是 len - 1，是为了允许答案落在末尾

            // 在 tails[0..len) 里找第一个 >= h 的位置
            // 循环结束时 lo == hi，这就是插入位置
            while (l < r) {
                int mid = l + (r - l) / 2;
                // 这题要求找第一个 >= h 的位置
                if (tails[mid] < height) {
                    l = mid + 1;
                } else {
                    r = mid; // 大于等于的mid的位置
                }
            }

            tails[l] = height; // 这里l = r = mid,表示替换或者追加到末尾

            // 这里说明比所有元素大，追加到末尾（l < len是替换，l = len是追加）
            if (l == len) {
                // 递增序列的长度+1
                len++;
            }
        }

        return len;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
