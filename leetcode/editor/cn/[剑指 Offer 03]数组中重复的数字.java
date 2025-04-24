//找出数组中重复的数字。
//
//
//在一个长度为 n 的数组 nums 里的所有数字都在 0～n-1 的范围内。数组中某些数字是重复的，但不知道有几个数字重复了，也不知道每个数字重复了几次。请
//找出数组中任意一个重复的数字。
//
// 示例 1：
//
// 输入：
//[2, 3, 1, 0, 2, 5, 3]
//输出：2 或 3
//
//
//
//
// 限制：
//
// 2 <= n <= 100000
// Related Topics 数组 哈希表 排序 👍 716 👎 0


import java.util.HashSet;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：哈希集合
 * 解法2：原地交换
 */
class Solution {
    public int findRepeatNumber(int[] nums) {
        return solution2(nums);
    }

    /**
     * 哈希集合
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public int solution1(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!set.add(nums[i])) {
                return nums[i];
            }
        }
        return -1;
    }

    /**
     * 原地交换
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1.将i索引和nums[i]索引交换位置，保证nums[i]位置的元素值和索引是相同的
     * <p>
     * #reference
     * https://leetcode-cn.com/problems/shu-zu-zhong-zhong-fu-de-shu-zi-lcof/solution/mian-shi-ti-03-shu-zu-zhong-zhong-fu-de-shu-zi-yua/
     */
    public int solution2(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            if (nums[i] == i) {
                i++;
                continue;
            }
            if (nums[nums[i]] == nums[i]) {
                return nums[i];
            }
            int temp = nums[i];
            nums[i] = nums[temp];
            nums[temp] = temp;
        }
        return -1;
    }

    public int solution0(int[] nums) {
        return -1;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
