//输入一个正整数 target ，输出所有和为 target 的连续正整数序列（至少含有两个数）。 
//
// 序列内的数字由小到大排列，不同序列按照首个数字从小到大排列。 
//
// 
//
// 示例 1： 
//
// 输入：target = 9
//输出：[[2,3,4],[4,5]]
// 
//
// 示例 2： 
//
// 输入：target = 15
//输出：[[1,2,3,4,5],[4,5,6],[7,8]]
// 
//
// 
//
// 限制： 
//
// 
// 1 <= target <= 10^5 
// 
//
// 
// Related Topics 数学 双指针 枚举 👍 383 👎 0

import java.util.List;
import java.util.ArrayList;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：暴力枚举
 * 解法2：求根公式
 * 解法3：枚举+数学优化
 */
class Solution {
    public int[][] findContinuousSequence(int target) {
        return solution3(target);
    }

    /**
     * 暴力枚举
     * 时间复杂度 On(根号n)
     * 空间复杂度 O(1)
     * #思路
     * 1.因为至少两个数，所以小的那个数可以从 target-1/2开始，也就是数的一半向下取整；
     * 2.每轮加上一个数，注意大于的情况直接跳过，小于的情况继续加；
     */
    public int[][] solution1(int target) {
        List<int[]> res = new ArrayList<>();
        int sum = 0;
        int limit = (target - 1) / 2;
        for (int i = 1; i <= limit; i++) {
            for (int j = i; ; j++) {
                sum += j;
                if (sum > target) {
                    sum = 0;
                    break;
                } else if (sum == target) {
                    int[] ans = new int[j - i + 1];
                    for (int k = i; k <= j; k++) {
                        ans[k - i] = k;
                    }
                    res.add(ans);
                    sum = 0;
                    break;
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }

    /**
     * 双指针
     * 时间复杂度 O(target)  因为两个指针的位置是相对单调不减，并且是向后的
     * 空间复杂度 O(1)
     * #思路
     * 1.方法1重复从i处枚举到j，其实i+1到j是坑定小于target的，所以可以给j+1，向后枚举；
     * 2.初始可以定义l= 1，r=2，相等时是左边指针向后偏移；
     */
    public int[][] solution3(int target) {
        List<int[]> res = new ArrayList<>();
        for (int l = 1, r = 2; l < r; ) {
            int sum = (l + r) * (r - l + 1) / 2;
            if (sum == target) {
                int[] ans = new int[r - l + 1];
                for (int i = l; i <= r; i++) {
                    ans[i - l] = i;
                }
                res.add(ans);
                l++;
                // 需要继续向后偏移
            } else if (sum < target) {
                r++;
            } else {
                l++;
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
