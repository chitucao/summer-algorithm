//给定一个排序的整数数组 nums ，其中元素的范围在 闭区间 [lower, upper] 当中，返回不包含在数组中的缺失区间。
//
// 示例：
//
// 输入: nums = [0, 1, 3, 50, 75], lower = 0 和 upper = 99,
//输出: ["2", "4->49", "51->74", "76->99"]
//
//
// Related Topics 数组 👍 99 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;

/**
 * 解法1：两个哨兵节点
 */
class Solution {
    public List<String> findMissingRanges(int[] nums, int lower, int upper) {
        return solution1(nums, lower, upper);
    }

    /**
     * 两个哨兵节点
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public List<String> solution1(int[] nums, int lower, int upper) {
        int n = nums.length;
        List<String> res = new ArrayList<>();

        // 添加两个哨兵节点
        int[] nums2 = new int[n + 2];
        System.arraycopy(nums, 0, nums2, 1, n);
        nums2[0] = lower - 1;
        nums2[n + 1] = upper + 1;

        // nums为空的情况
        if (n == 0) {
            if (lower == upper) {
                res.add(lower + "");
            } else {
                res.add(lower + "->" + upper);
            }
            return res;
        }

        for (int i = 1; i < n + 2; i++) {
            int n1 = nums2[i - 1];
            int n2 = nums2[i];

            // 主要是间隔不等于1的时候需要添加区间
            if (n2 - n1 != 1) {
                int l = n1 + 1;
                int r = n2 - 1;
                String s = "";
                if (l == r) {
                    s = l + "";
                } else {
                    s = l + "->" + r;
                }
                res.add(s);
            }
        }

        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
