//给定一个未排序的整数数组 nums ，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。
//
// 请你设计并实现时间复杂度为 O(n) 的算法解决此问题。
//
//
//
// 示例 1：
//
//
//输入：nums = [100,4,200,1,3,2]
//输出：4
//解释：最长数字连续序列是 [1, 2, 3, 4]。它的长度为 4。
//
// 示例 2：
//
//
//输入：nums = [0,3,7,2,5,8,4,6,0,1]
//输出：9
//
//
//
//
// 提示：
//
//
// 0 <= nums.length <= 10⁵
// -10⁹ <= nums[i] <= 10⁹
//
// Related Topics 并查集 数组 哈希表 👍 1182 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.HashSet;

/**
 * 解法1：哈希集合
 */
class Solution {
    public int longestConsecutive(int[] nums) {
        return solution0(nums);
    }

    /**
     * 哈希集合
     * 时间复杂度 O(n)   第一次遍历录入所有的数，第二次遍历会遍历每个数一次
     * 空间复杂度 O(n)
     */
    public int solution1(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int ans = 0;
        for (int num : nums) {
            if (!set.contains(num - 1)) {
                int len = 1;
                int tempNum = num;
                while (set.contains(tempNum + 1)) {
                    len += 1;
                    tempNum += 1;
                }
                ans = Math.max(len, ans);
            }
        }
        return ans;
    }

    public int solution0(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int ans = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int len = 1;
                int cur = num;
                while (set.contains(cur + 1)) {
                    len++;
                    cur++;
                }
                ans = Math.max(ans, len);
            }
        }
        return ans;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
