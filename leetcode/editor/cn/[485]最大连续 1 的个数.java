//给定一个二进制数组 nums ， 计算其中最大连续 1 的个数。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,1,0,1,1,1]
//输出：3
//解释：开头的两位和最后的三位都是连续 1 ，所以最大连续 1 的个数是 3.
// 
//
// 示例 2: 
//
// 
//输入：nums = [1,0,1,1,0,1]
//输出：2
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁵ 
// nums[i] 不是 0 就是 1. 
// 
//
// Related Topics 数组 👍 505 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        return solution2(nums);
    }

    /**
     * 一次遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution1(int[] nums) {
        int n = nums.length, ans = 0, i = 0;
        while (i < n) {
            if (nums[i] == 0) {
                i++;
                continue;
            }
            int start = i;
            while (i < n && nums[i] == 1) {
                i++;
            }
            ans = Math.max(ans, i - start); // 这一段是 [start, i)
        }
        return ans;
    }

    public int solution2(int[] nums) {
        int count = 0, ans = 0;
        for (int num : nums) {
            if (num == 0) {
                count = 0;
            } else {
                count++;
                ans = Math.max(count, ans);
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
