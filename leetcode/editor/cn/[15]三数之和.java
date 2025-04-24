//给你一个包含 n 个整数的数组 nums，判断 nums 中是否存在三个元素 a，b，c ，使得 a + b + c = 0 ？请你找出所有和为 0 且不重
//复的三元组。
//
// 注意：答案中不可以包含重复的三元组。
//
//
//
// 示例 1：
//
//
//输入：nums = [-1,0,1,2,-1,-4]
//输出：[[-1,-1,2],[-1,0,1]]
//
//
// 示例 2：
//
//
//输入：nums = []
//输出：[]
//
//
// 示例 3：
//
//
//输入：nums = [0]
//输出：[]
//
//
//
//
// 提示：
//
//
// 0 <= nums.length <= 3000
// -10⁵ <= nums[i] <= 10⁵
//
// Related Topics 数组 双指针 排序 👍 4004 👎 0

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：排序+双指针
 */
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        return solution0(nums);
    }

    /**
     * 排序+双指针
     * 时间复杂度 O(n^2)  外层遍历x内层双指针
     * 空间复杂度 O(logn) 主要是排序的快排空间复杂度O(logn)，如果入参nums不允许修改，那么空间复杂度为O(n)
     * <p>
     * #思路
     * 1.从小到达排序找到小于等于0的元素遍历 （这里注意相同的小于等于0的元素，前面的已经考虑到后面的情况了）
     * 2.双指针判断后面两个元素 （这里同样需要考虑相同元素的情况）
     * tip 2022.02.08 注意3处while
     */
    public List<List<Integer>> solution1(int[] nums) {
        List<List<Integer>> res = new ArrayList<List<Integer>>();

        Arrays.sort(nums);   // 先排序

        int len = nums.length;
        for (int i = 0; i < len; i++) {
            // 提前退出条件，后面两个元素是在i+1和len-1之间取的，也就是比nums[i]大或相等
            if (nums[i] > 0) {
                break;
            }

            // 相邻两位相等时，前面的已经包含到后面的情况了，后面的直接跳过
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int target = 0 - nums[i];
            int l = i + 1;
            int r = len - 1;    // 注意这里r的初始值
            while (l < r) {
                if (nums[l] + nums[r] == target) {
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));

                    // 注意考虑相邻元素相等的情况
                    while (l < r && nums[l] == nums[l + 1]) {
                        l++;
                    }
                    while (l < r && nums[r] == nums[r - 1]) {   // l < r 能够保证 r-1 >= l
                        r--;
                    }
                    // 这里同时缩减不要忘记了
                    l++;
                    r--;
                } else if (nums[l] + nums[r] < target) {
                    l++;
                } else {
                    r--;
                }
            }
        }
        return res;
    }


    public List<List<Integer>> solution0(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        int n = nums.length;

        Arrays.sort(nums);

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                break;
            }
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int l = i + 1;
            int r = n - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == 0) {
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    while (l < r && nums[l + 1] == nums[l]) {
                        l++;
                    }
                    while (l < r && nums[r - 1] == nums[r]) {
                        r--;
                    }
                    l++;
                    r--;
                } else if (sum < 0) {
                    l++;
                } else if (sum > 0) {
                    r--;
                }
            }
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
