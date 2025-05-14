//给你一个由 正 整数组成的数组 nums 。 
//
// 如果数组中的某个子数组满足下述条件，则称之为 完全子数组 ： 
//
// 
// 子数组中 不同 元素的数目等于整个数组不同元素的数目。 
// 
//
// 返回数组中 完全子数组 的数目。 
//
// 子数组 是数组中的一个连续非空序列。 
//
// 
//
// 示例 1： 
//
// 输入：nums = [1,3,1,2,2]
//输出：4
//解释：完全子数组有：[1,3,1,2]、[1,3,1,2,2]、[3,1,2] 和 [3,1,2,2] 。
// 
//
// 示例 2： 
//
// 输入：nums = [5,5,5,5]
//输出：10
//解释：数组仅由整数 5 组成，所以任意子数组都满足完全子数组的条件。子数组的总数为 10 。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 1000 
// 1 <= nums[i] <= 2000 
// 
//
// Related Topics 数组 哈希表 滑动窗口 👍 77 👎 0

import java.util.HashMap;
import java.util.Map;

/**
 * 解法1：哈希表+滑动窗口
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int countCompleteSubarrays(int[] nums) {
        return solution1(nums);
    }

    /**
     * 哈希表+滑动窗口
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)   distinct一次，指针两次
     */
    public int solution1(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> cntMap = new HashMap<>();
        for (int num : nums) {
            cntMap.put(num, cntMap.getOrDefault(num, 0) + 1);
        }
        int distinctCnt = cntMap.size();

        cntMap.clear();
        int ans = 0;
        int right = 0;

        for (int left = 0; left < n; left++) {
            if (left > 0) {
                int remove = nums[left - 1];
                cntMap.put(remove, cntMap.get(remove) - 1);
                if (cntMap.get(remove) == 0) {
                    cntMap.remove(remove);
                }
            }
            while (right < n && cntMap.size() < distinctCnt) {
                int add = nums[right];
                cntMap.put(add, cntMap.getOrDefault(add, 0) + 1);
                right++;
            }
            if (cntMap.size() == distinctCnt) {
                ans += (n - right + 1);
            }

        }

        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
