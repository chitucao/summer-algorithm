//给你一个整数数组 nums ，请你找出一个具有最大和的连续子数组（子数组最少包含一个元素），返回其最大和。
//
// 子数组 是数组中的一个连续部分。
//
//
//
// 示例 1：
//
//
//输入：nums = [-2,1,-3,4,-1,2,1,-5,4]
//输出：6
//解释：连续子数组 [4,-1,2,1] 的和最大，为 6 。
//
//
// 示例 2：
//
//
//输入：nums = [1]
//输出：1
//
//
// 示例 3：
//
//
//输入：nums = [5,4,-1,7,8]
//输出：23
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 10⁵
// -10⁴ <= nums[i] <= 10⁴
//
//
//
//
// 进阶：如果你已经实现复杂度为 O(n) 的解法，尝试使用更为精妙的 分治法 求解。
// Related Topics 数组 分治 动态规划 👍 4315 👎 0

/**
 * 解法1：动态规划
 * 解法2：分治
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maxSubArray(int[] nums) {
        return solution0(nums);
    }

    /**
     * 动态规划
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 注意ans默认初始化为第一个元素的值；
     * 1.对于每个数，判断是否需要加上他前面的那一段，可以拿到每一段的最大值（定义为pre）;
     * 2.比较每一段的最大值;
     */
    public static int solution1(int[] nums) {
        int pre = 0;
        int ans = nums[0];

        for (int num : nums) {
            pre = Math.max(num, pre + num);
            ans = Math.max(ans, pre);
        }

        return ans;
    }


    /**
     * 分治 分解成区间问题
     * 时间复杂度 O(n)       渐进分析，有点懵
     * 空间复杂度 O(logn)    递归栈所消耗的空间0
     * #思路
     * <p>
     * #Tip
     * 优点，虽然慢点，但是堆化存储以后除了可以解决[0,n-1]的问题，也能解决任意区间的问题；
     */
    private static class Status {
        int iSum;   // 区间总值
        int lSum;   // 以l为左端点的最大值
        int rSum;   // 以r为右端点的最大值
        int mSum;   // 区间最大值

        public Status(int iSum, int lSum, int rSum, int mSum) {
            this.iSum = iSum;
            this.lSum = lSum;
            this.rSum = rSum;
            this.mSum = mSum;
        }
    }

    public int solution2(int[] nums) {
        return getInfo(nums, 0, nums.length - 1).mSum;
    }

    private Status getInfo(int[] nums, int l, int r) {
        if (l == r) {
            return new Status(nums[l], nums[l], nums[l], nums[l]);
        }

        // 注意位运算的优先级，后面需要加上大括号
        int mid = l + ((r - l) >> 1);
        Status lSub = getInfo(nums, l, mid);
        Status rSub = getInfo(nums, mid + 1, r);

        return pushUp(lSub, rSub);
    }

    private Status pushUp(Status lSub, Status rSub) {
        // 跨mid和不跨mid
        int iSum = lSub.iSum + rSub.iSum;
        int lSum = Math.max(lSub.lSum, lSub.iSum + rSub.lSum);
        int rSum = Math.max(rSub.rSum, rSub.iSum + lSub.rSum);
        int mSum = Math.max(Math.max(lSub.mSum, rSub.mSum), lSub.rSum + rSub.lSum);     // 注意这里是各自的最大值，不是端点的最大值
        return new Status(iSum, lSum, rSum, mSum);
    }

    private Status0 getInfo0(int[] nums, int l, int r) {
        if (l == r) {
            return new Status0(nums[l], nums[l], nums[l], nums[l]);
        }

        int mid = l + (r - l) / 2;
        Status0 lSub = getInfo0(nums, l, mid);
        Status0 rSub = getInfo0(nums, mid + 1, r);
        return pushUp0(lSub, rSub);
    }

    private Status0 pushUp0(Status0 lSub, Status0 rSub) {
        int iSum = lSub.iSum + rSub.iSum;
        int lSum = Math.max(lSub.lSum, lSub.iSum + rSub.lSum);
        int rSum = Math.max(rSub.rSum, lSub.rSum + rSub.iSum);
        int mSum = Math.max(Math.max(lSub.mSum, rSub.mSum), lSub.rSum + rSub.lSum);
        return new Status0(iSum, lSum, rSum, mSum);
    }

    class Status0 {

        int iSum;
        int lSum;
        int rSum;
        int mSum;

        public Status0(int iSum, int lSum, int rSum, int mSum) {
            this.iSum = iSum;
            this.lSum = lSum;
            this.rSum = rSum;
            this.mSum = mSum;
        }
    }

    public int solution0(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int pre = 0;
        int ans = nums[0];
        for (int num : nums) {
            pre = Math.max(num, pre + num);
            ans = Math.max(ans, pre);
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
