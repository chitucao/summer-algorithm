//和谐数组是指一个数组里元素的最大值和最小值之间的差别 正好是 1 。 
//
// 现在，给你一个整数数组 nums ，请你在所有可能的子序列中找到最长的和谐子序列的长度。 
//
// 数组的子序列是一个由数组派生出来的序列，它可以通过删除一些元素或不删除元素、且不改变其余元素的顺序而得到。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,3,2,2,5,2,3,7]
//输出：5
//解释：最长的和谐子序列是 [3,2,2,2,3]
// 
//
// 示例 2： 
//
// 
//输入：nums = [1,2,3,4]
//输出：2
// 
//
// 示例 3： 
//
// 
//输入：nums = [1,1,1,1]
//输出：0
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 2 * 10⁴ 
// -10⁹ <= nums[i] <= 10⁹ 
// 
// Related Topics 数组 哈希表 排序 👍 317 👎 0


import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：排序双指针
 * 解法2：哈希遍历
 */
class Solution {
    public int findLHS(int[] nums) {
        return solution2(nums);
    }

    /**
     * 排序双指针
     * 时间复杂度 O(nlog(n))  其中排序O(nlog(n)) 遍历2n
     * 空间复杂度 O(1)
     */
    public int solution1(int[] nums) {
        int n = nums.length;
        int begin = 0;
        int ans = 0;

        Arrays.sort(nums);

        for (int end = 0; end < n; end++) {
            while (nums[end] - nums[begin] > 1) {
                begin++;
            }
            if (nums[end] - nums[begin] == 1) {
                ans = Math.max(ans, end - begin + 1);
            }
        }

        return ans;
    }

    /**
     * 哈希统计和相邻遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public int solution2(int[] nums) {
        int ans = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (Integer num : map.keySet()) {
            if (map.containsKey(num + 1)) {
                ans = Math.max(ans, map.get(num) + map.get(num + 1));
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
