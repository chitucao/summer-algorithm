//给你一个整数数组 nums 和一个整数 k ，判断数组中是否存在两个 不同的索引 i 和 j ，满足 nums[i] == nums[j] 且 abs(i 
//- j) <= k 。如果存在，返回 true ；否则，返回 false 。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,2,3,1], k = 3
//输出：true 
//
// 示例 2： 
//
// 
//输入：nums = [1,0,1,1], k = 1
//输出：true 
//
// 示例 3： 
//
// 
//输入：nums = [1,2,3,1,2,3], k = 2
//输出：false 
//
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁵ 
// -10⁹ <= nums[i] <= 10⁹ 
// 0 <= k <= 10⁵ 
// 
//
// Related Topics 数组 哈希表 滑动窗口 👍 879 👎 0

/**
 * 解法1：哈希映射
 * 解法2：哈希集合+滑动窗口    PF
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        return solution1(nums, k);
    }

    /**
     * 哈希表
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public boolean solution1(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap();
        for (int i = 0; i < n; i++) {
            int num = nums[i];
            if (map.containsKey(num) && (i - map.get(num)) <= k) {
                return true;
            }
            map.put(num, i);
        }
        return false;
    }

    /**
    * 滑动窗口+哈希映射
    * 时间复杂度 O(n)
    * 空间复杂度 O(k)
     *
     * # 思路
     * 只需要存储k这一段的数据就行了
    */
    public boolean solution2(int[] nums, int k) {
        int n = nums.length;
        Set<Integer> set = new HashSet();
        for (int i = 0; i < n; i++) {
            int num = nums[i];
            // 这里说明i比k多一个，所以是 [i-k， 到 i-1]，要去掉i-k-1
            if (i > k) {
                set.remove(nums[i - k - 1]);
            }
            if (!set.add(num)) {
                return true;
            }
        }
        return false;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
