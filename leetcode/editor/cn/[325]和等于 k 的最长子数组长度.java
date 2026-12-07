//给定一个数组 nums 和一个目标值 k，找到和等于 k 的最长连续子数组长度。如果不存在任意一个符合要求的子数组，则返回 0。 
//
// 
//
// 示例 1: 
//
// 
//输入: nums = [1,-1,5,-2,3], k = 3
//输出: 4 
//解释: 子数组 [1, -1, 5, -2] 和等于 3，且长度最长。
// 
//
// 示例 2: 
//
// 
//输入: nums = [-2,-1,2,1], k = 1
//输出: 2 
//解释: 子数组 [-1, 2] 和等于 1，且长度最长。 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 2 * 10⁵ 
// -10⁴ <= nums[i] <= 10⁴ 
// -10⁹ <= k <= 10⁹ 
// 
//
// Related Topics 数组 哈希表 前缀和 👍 259 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：哈希+前缀和
 */
class Solution {
    public int maxSubArrayLen(int[] nums, int k) {
        return solution1(nums, k);
    }

    /**
     * 哈希+前缀和
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public int solution1(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap();

        // 这里注意比如就是从头开始数组的情况
        map.put(0, -1);

        int sum = 0;
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            sum += num;
            Integer lIdx = map.get(sum - k);
            if (lIdx != null) {
                // 这里直接减去就行了，不需要加上1
                ans = Math.max(ans, i - lIdx);
            }
            map.putIfAbsent(sum, i);
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
