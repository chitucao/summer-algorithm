//你是一个专业的小偷，计划偷窃沿街的房屋，每间房内都藏有一定的现金。这个地方所有的房屋都 围成一圈 ，这意味着第一个房屋和最后一个房屋是紧挨着的。同时，相邻的
//房屋装有相互连通的防盗系统，如果两间相邻的房屋在同一晚上被小偷闯入，系统会自动报警 。
//
// 给定一个代表每个房屋存放金额的非负整数数组，计算你 在不触动警报装置的情况下 ，今晚能够偷窃到的最高金额。
//
//
//
// 示例 1：
//
//
//输入：nums = [2,3,2]
//输出：3
//解释：你不能先偷窃 1 号房屋（金额 = 2），然后偷窃 3 号房屋（金额 = 2）, 因为他们是相邻的。
//
//
// 示例 2：
//
//
//输入：nums = [1,2,3,1]
//输出：4
//解释：你可以先偷窃 1 号房屋（金额 = 1），然后偷窃 3 号房屋（金额 = 3）。
//     偷窃到的最高金额 = 1 + 3 = 4 。
//
// 示例 3：
//
//
//输入：nums = [1,2,3]
//输出：3
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 100
// 0 <= nums[i] <= 1000
//
// Related Topics 数组 动态规划 👍 965 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：滚动数组
 * 解法2：动态规划
 */
class Solution {
    public int rob(int[] nums) {
        return solution0(nums);
    }

    /**
     * 滚动数组
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 1.只有1间房子直接返回；
     * 2.2间房子选择其中一间返回；
     * 3.3间及以上，要求第一间和最后一间不相邻，选择[0,n-2] 和[1,n-1]的最大值
     */
    public int solution1(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;
        if (nums.length == 1) {
            return nums[0];
        }
        if (nums.length == 2) {
            return Math.max(nums[0], nums[1]);
        }
        return Math.max(rollRob(nums, 0, n - 2), rollRob(nums, 1, n - 1));
    }

    private int rollRob(int[] nums, int l, int r) {
        int first = nums[l];
        int second = Math.max(nums[l], nums[l + 1]);    // second初始化为两个中较大的那个
        int temp;
        for (int i = l + 2; i <= r; i++) {  // 注意这里的位置l+2到r
            temp = second;
            second = Math.max(second, first + nums[i]);
            first = temp;
        }
        return second;
    }

    public int solution0(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;
        if (nums.length == 1) {
            return nums[0];
        }
        if (nums.length == 2) {
            return Math.max(nums[0], nums[1]);
        }
        return Math.max(roll(nums, 0, n - 2), roll(nums, 1, n - 1));
    }

    private int roll(int[] nums, int l, int r) {
        int first = nums[l];
        int second = Math.max(nums[l], nums[l + 1]);

        int temp;
        for (int i = l + 2; i <= r; i++) {
            temp = second;
            second = Math.max(second, first + nums[i]);
            first = temp;
        }
        return second;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
