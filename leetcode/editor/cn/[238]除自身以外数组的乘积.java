//给你一个整数数组 nums，返回 数组 answer ，其中 answer[i] 等于 nums 中除 nums[i] 之外其余各元素的乘积 。
//
// 题目数据 保证 数组 nums之中任意元素的全部前缀元素和后缀的乘积都在 32 位 整数范围内。
//
// 请不要使用除法，且在 O(n) 时间复杂度内完成此题。
//
//
//
// 示例 1:
//
//
//输入: nums = [1,2,3,4]
//输出: [24,12,8,6]
//
//
// 示例 2:
//
//
//输入: nums = [-1,1,0,-3,3]
//输出: [0,0,9,0,0]
//
//
//
//
// 提示：
//
//
// 2 <= nums.length <= 10⁵
// -30 <= nums[i] <= 30
// 保证 数组 nums之中任意元素的全部前缀元素和后缀的乘积都在 32 位 整数范围内
//
//
//
//
// 进阶：你可以在 O(1) 的额外空间复杂度内完成这个题目吗？（ 出于对空间复杂度分析的目的，输出数组不被视为额外空间。）
//
// Related Topics 数组 前缀和 👍 1338 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：左右乘积列表
 * 解法2：左右乘积列表 复用构造
 */
class Solution {
    public int[] productExceptSelf(int[] nums) {
        return solution0(nums);
    }

    /**
     * 左右乘积列表
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 递推出左/右边的递推乘积，然后遍历左右相乘，一共三次遍历
     */
    public int[] solution1(int[] nums) {
        int n = nums.length;

        int[] L = new int[n];
        int[] R = new int[n];

        int[] ans = new int[n];

        // 初始化0位置的值，递推i值，注意这里是i-1
        L[0] = 1;
        for (int i = 1; i < n; i++) {
            L[i] = L[i - 1] * nums[i - 1];
        }

        R[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            R[i] = R[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < n; i++) {
            ans[i] = L[i] * R[i];
        }

        return ans;
    }

    /**
     * 左右乘积列表
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 递推出左/右边的递推乘积，然后遍历左右相乘，一共三次遍历
     */
    public int[] solution2(int[] nums) {
        int n = nums.length;

        int[] ans = new int[n];
        ans[0] = 1;
        for (int i = 1; i < n; i++) {
            ans[i] = ans[i - 1] * nums[i - 1];
        }

        int R = 1;
        for (int i = n - 1; i >= 0; i--) {
            ans[i] = ans[i] * R;
            R *= nums[i];
        }

        return ans;
    }

    public int[] solution0(int[] nums) {
        int n = nums.length;

        int[] L = new int[n];
        L[0] = 1;
        for (int i = 1; i < n; i++) {
            L[i] = L[i - 1] * nums[i - 1];
        }

        int R = 1;
        for (int i = n - 1; i >= 0; i--) {
            L[i] = L[i] * R;
            R = R * nums[i];
        }

        return L;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
