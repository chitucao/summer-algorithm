//给你一个非负整数数组 nums ，你最初位于数组的第一个位置。 
//
// 数组中的每个元素代表你在该位置可以跳跃的最大长度。 
//
// 你的目标是使用最少的跳跃次数到达数组的最后一个位置。 
//
// 假设你总是可以到达数组的最后一个位置。 
//
// 
//
// 示例 1: 
//
// 
//输入: nums = [2,3,1,1,4]
//输出: 2
//解释: 跳到最后一个位置的最小跳跃数是 2。
//     从下标为 0 跳到下标为 1 的位置，跳 1 步，然后跳 3 步到达数组的最后一个位置。
// 
//
// 示例 2: 
//
// 
//输入: nums = [2,3,0,1,4]
//输出: 2
// 
//
// 
//
// 提示: 
//
// 
// 1 <= nums.length <= 10⁴ 
// 0 <= nums[i] <= 1000 
// 
// Related Topics 贪心 数组 动态规划 👍 1401 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：反向查找出发位置
 * 解法2：贪心正向查找最大位置
 */
class Solution {
    public int jump(int[] nums) {
        return solution1(nums);
    }

    /**
     * 反向查找出发位置
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(1)
     */
    public int solution1(int[] nums) {
        int position = nums.length - 1;
        int step = 0;

        while (position > 0) {
            for (int i = 0; i < position; i++) {
                if (i + nums[i] >= position) {
                    position = i;   // position的位置设置为i
                    step++;
                    break;  // 注意这里需要break然后重新从前向后查找
                }
            }
        }
        return step;
    }

    /**
     * 贪心查找最大位置
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 在遍历数组时，我们不访问最后一个元素，这是因为在访问最后一个元素之前，我们的边界一定大于等于最后一个位置，
     * 否则就无法跳到最后一个位置了。如果访问最后一个元素，
     * 在边界正好为最后一个位置的情况下，我们会增加一次「不必要的跳跃次数」，因此我们不必访问最后一个元素。
     */
    public int solution2(int[] nums) {
        int n = nums.length;

        int max = 0;
        int end = 0;

        int step = 0;

        for (int i = 0; i < n - 1; i++) {   // 注意这里不需要访问最后一个位置
            max = Math.max(max, i + nums[i]);
            if (i == end) {
                end = max;
                step++;
            }
        }
        return step;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
