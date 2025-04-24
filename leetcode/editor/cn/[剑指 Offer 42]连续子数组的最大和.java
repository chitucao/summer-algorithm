//输入一个整型数组，数组中的一个或连续多个整数组成一个子数组。求所有子数组的和的最大值。 
//
// 要求时间复杂度为O(n)。 
//
// 
//
// 示例1: 
//
// 输入: nums = [-2,1,-3,4,-1,2,1,-5,4]
//输出: 6
//解释: 连续子数组 [4,-1,2,1] 的和最大，为 6。 
//
// 
//
// 提示： 
//
// 
// 1 <= arr.length <= 10^5 
// -100 <= arr[i] <= 100 
// 
//
// 注意：本题与主站 53 题相同：https://leetcode-cn.com/problems/maximum-subarray/ 
//
// 
// Related Topics 数组 分治 动态规划 👍 465 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：动态规划
 * 解法2：分治
 */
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
     * 1.对于每个数，判断是否需要加上他前面的那一段，可以拿到每一段的最大值（定义为pre）;
     * 2.比较每一段的最大值;
     */
    public int solution1(int[] nums) {
        int pre = 0;
        int maxAns = nums[0];
        for (int num : nums) {
            pre = Math.max(num, pre + num);     // 注意这里是拿num和pre+num比较，num是新的一段的开始
            maxAns = Math.max(pre, maxAns);
        }
        return maxAns;
    }


    /**
     * 分治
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
        int mSum = Math.max(Math.max(lSub.mSum, rSub.mSum), lSub.rSum + rSub.lSum);
        return new Status(iSum, lSum, rSum, mSum);
    }

    public int solution0(int[] nums) {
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
