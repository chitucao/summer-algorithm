//给你一个长度为 n 的整数数组 nums 和 一个目标值 target。请你从 nums 中选出三个整数，使它们的和与 target 最接近。
//
// 返回这三个数的和。
//
// 假定每组输入只存在恰好一个解。
//
//
//
// 示例 1：
//
//
//输入：nums = [-1,2,1,-4], target = 1
//输出：2
//解释：与 target 最接近的和是 2 (-1 + 2 + 1 = 2) 。
//
//
// 示例 2：
//
//
//输入：nums = [0,0,0], target = 1
//输出：0
//
//
//
//
// 提示：
//
//
// 3 <= nums.length <= 1000
// -1000 <= nums[i] <= 1000
// -10⁴ <= target <= 10⁴
//
// Related Topics 数组 双指针 排序 👍 1041 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;

/**
 * 解法1：排序+双指针
 */
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        return solution0(nums, target);
    }

    /**
     * 排序+双指针
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(logn)
     */
    public int solution1(int[] nums, int target) {

        int n = nums.length;
        Arrays.sort(nums);

        int ans = Integer.MAX_VALUE;    // 因为题目给定条件的和比较小，从0到1000
        for (int i = 0; i < n; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int l = i + 1;
            int r = n - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == target) {
                    return sum;
                } else if (sum < target) {
                    // 这里注意相同元素的问题
                    while (l < r && nums[l] == nums[l + 1]) {
                        l++;
                    }
                    l++;
                } else {
                    while (l < r && nums[r] == nums[r - 1]) {
                        r--;
                    }
                    r--;
                }

                // 这里注意判断最小值
                if (Math.abs(sum - target) < Math.abs(ans - target)) {
                    ans = sum;
                }
            }
        }
        return ans;
    }

    /**
     * 排序+双指针
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(logn)
     */
    public int solution0(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int l = i + 1;
            int r = n - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == target) {
                    return sum;
                } else if (sum < target) {
                    while (l < r && nums[l + 1] == nums[l]) {
                        l++;
                    }
                    l++;
                } else {
                    while (l < r && nums[r - 1] == nums[r]) {
                        r--;
                    }
                    r--;
                }

                if (Math.abs(sum - target) < Math.abs(ans - target)) {
                    ans = sum;
                }
            }
        }
        return ans;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
