//给你一个未排序的整数数组 nums ，请你找出其中没有出现的最小的正整数。
//请你实现时间复杂度为 O(n) 并且只使用常数级别额外空间的解决方案。
//
//
//
// 示例 1：
//
//
//输入：nums = [1,2,0]
//输出：3
//
//
// 示例 2：
//
//
//输入：nums = [3,4,-1,1]
//输出：2
//
//
// 示例 3：
//
//
//输入：nums = [7,8,9,11,12]
//输出：1
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 5 * 10⁵
// -2³¹ <= nums[i] <= 2³¹ - 1
//
// Related Topics 数组 哈希表 👍 1268 👎 0


import java.util.Arrays;
import java.util.concurrent.TimeUnit;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：标记遍历法
 * 解法2：交换   PF
 */
class Solution {
    public int firstMissingPositive(int[] nums) {
        return solution0(nums);
    }

    /**
     * 遍历标记法
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1.第一次遍历找到<=0的数，标记为len+1;
     * 2.第二次遍历将存在正确位置的数标记为负数（发现小于n的数将数组对应索引-1的位置标记为负数）(这样缺失的位置还是正数)；
     * 3.第三次遍历，找到第一个为正数的索引位置，返回索引+1；
     * <p>
     * 其实就是排除掉所有的负数和满足的数，然后遍历找到第一个正确的位置
     */
    public int solution1(int[] nums) {
        int len = nums.length;

        // 如果对应位置<=0，用最大的正数n+1表示（保证后面不会被覆盖）
        for (int i = 0; i < len; i++) {
            if (nums[i] <= 0) {
                nums[i] = len + 1;
            }
        }

        // 其中有<=n的数存在时，例如1，需要将0的位置标记为负，例如n，需要将n-1的位置标记为负
        // 这里的两次abs取绝对值是因为遍历过程中可能会将对应的位置设置为负数
        for (int i = 0; i < len; i++) {
            int num = Math.abs(nums[i]);
            if (num <= len) {
                nums[num - 1] = -Math.abs(nums[num - 1]);   // 注意这里是将num-1的位置反转
            }
        }

        // 取第一个为正的数
        for (int i = 0; i < len; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }
        return len + 1; // 都不缺失，就返回下一个元素
    }

    /**
     * 交换
     * 时间复杂度O(n)
     * 空间复杂度O(1)
     * #思路
     * 需要注意死循环问题
     */
    public int solution2(int[] nums) {
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            // 注意这里的nums[i]在每轮会变，会遍历多次
            // 这里是将正数的num放到正确的位置
            // 注意这里的范围判断， nums[i] > 0 && nums[i] <= n
            while (nums[i] > 0 && nums[i] <= len && nums[i] != nums[nums[i] - 1]) {
                swap(nums, i, nums[i] - 1);
            }
        }

        // 找到第一个不在正确位置的元素
        for (int i = 0; i < len; i++) {
            if (nums[i] != i + 1) {     // 注意这里和上面不同，是和i+1比较
                return i + 1;
            }
        }
        return len + 1;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public int solution0(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[i] != nums[nums[i] - 1]) {
                swap(nums, i, nums[i] - 1);
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
