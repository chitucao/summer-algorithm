//n 个孩子站成一排。给你一个整数数组 ratings 表示每个孩子的评分。
//
// 你需要按照以下要求，给这些孩子分发糖果：
//
//
// 每个孩子至少分配到 1 个糖果。
// 相邻两个孩子评分更高的孩子会获得更多的糖果。
//
//
// 请你给每个孩子分发糖果，计算并返回需要准备的 最少糖果数目 。
//
//
//
// 示例 1：
//
//
//输入：ratings = [1,0,2]
//输出：5
//解释：你可以分别给第一个、第二个、第三个孩子分发 2、1、2 颗糖果。
//
//
// 示例 2：
//
//
//输入：ratings = [1,2,2]
//输出：4
//解释：你可以分别给第一个、第二个、第三个孩子分发 1、2、1 颗糖果。
//     第三个孩子只得到 1 颗糖果，这满足题面中的两个条件。
//
//
//
// 提示：
//
//
// n == ratings.length
// 1 <= n <= 2 * 10⁴
// 0 <= ratings[i] <= 2 * 10⁴
//
// Related Topics 贪心 数组 👍 757 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：两次遍历
 * 解法2：贪心 常数空间遍历
 */
class Solution {
    public int candy(int[] ratings) {
        return solution0(ratings);
    }

    /**
     * 两次遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 一次从左向右遍历，一次从右向左遍历，当遇到后面的分数比前面的分数高时，对应糖果+1，否则只需要一个；
     * 然后取对应位置两次遍历得到的最大值，统计数量
     */
    public int solution1(int[] ratings) {
        if (ratings == null || ratings.length == 0) {
            return 0;
        }
        int n = ratings.length;

        // 一次遍历从左到右
        int[] left = new int[n];
        for (int i = 0; i < n; i++) {
            if (i > 0 && ratings[i] > ratings[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }
        int ans = 0;
        int right = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (i < n - 1 && ratings[i] > ratings[i + 1]) {
                right++;
            } else {
                right = 1;
            }
            ans += Math.max(right, left[i]);
        }
        return ans;
    }

    /**
     * 贪心 常数空间遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 相邻的元素要么相差1（递增），要么重置为1；
     * 峰值那个元素既可以理解为递增序列那个，也可以理解为递减序列那个；
     * 注意一个特殊情况，如果峰值dec == inc，必须再次dec++，才能保证满足两边；
     * 我们只关心递增或者递减序列的长度，定义三个变量inc、dec、pre分别表示序列长度和前一个人分得的糖果；
     */
    public int solution2(int[] ratings) {
        if (ratings == null || ratings.length == 0) {
            return 0;
        }

        int n = ratings.length;

        int inc = 1;
        int dec = 0;
        int pre = 1;

        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (ratings[i] >= ratings[i - 1]) { // 注意是>=
                dec = 0;    // 重置desc
                pre = ratings[i] == ratings[i - 1] ? 1 : pre + 1;
                ans += pre;
                inc = pre;
            } else {
                pre = 1;    // 重置pre

                dec++;  // 不需要考虑自增的情况，直接+1
                if (dec == inc) {   // 注意inc和dec相等时，需要再次++
                    dec++;
                }
                ans += dec;
            }
        }
        return ans;
    }

    public int solution0(int[] ratings) {
//        if (ratings == null || ratings.length == 0) {
//            return 0;
//        }
//        int n = ratings.length;
//        int ans = 0;
//        int[] left = new int[n];
//        for (int i = 0; i < n; i++) {
//            if (i > 0 && ratings[i] > ratings[i - 1]) {
//                left[i] = left[i - 1] + 1;
//            } else {
//                left[i] = 1;
//            }
//        }
//        int right = 0;
//        for (int i = n - 1; i >= 0; i--) {
//            if (i < n - 1 && ratings[i] > ratings[i + 1]) {
//                right += 1;
//            } else {
//                right = 1;
//            }
//            ans += Math.max(left[i], right);
//        }
//        return ans;
        if (ratings == null || ratings.length == 0) {
            return 0;
        }
        int n = ratings.length;

        int[] left = new int[n];

        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (i > 0 && ratings[i] > ratings[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }
        int right = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (i < n - 1 && ratings[i] > ratings[i + 1]) {
                right += 1;
            } else {
                right = 1;
            }
            ans += Math.max(right, left[i]);
        }

        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
