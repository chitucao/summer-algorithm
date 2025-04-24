//给定一个大小为 n 的数组，找到其中的多数元素。多数元素是指在数组中出现次数 大于 ⌊ n/2 ⌋ 的元素。
//
// 你可以假设数组是非空的，并且给定的数组总是存在多数元素。
//
//
//
// 示例 1：
//
//
//输入：[3,2,3]
//输出：3
//
// 示例 2：
//
//
//输入：[2,2,1,1,1,2,2]
//输出：2
//
//
//
//
// 进阶：
//
//
// 尝试设计时间复杂度为 O(n)、空间复杂度为 O(1) 的算法解决此问题。
//
// Related Topics 数组 哈希表 分治 计数 排序 👍 1204 👎 0

import com.sun.javafx.robot.FXRobotImage;
import sun.security.util.Length;

import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：哈希表统计
 * 解法2：排序求中位数
 * 解法3：随机化
 * 解法4：分治
 * 解法5：Boyer-Moore投票算法 PF
 */
class Solution {
    public int majorityElement(int[] nums) {
        return solution0(nums);
    }

    /**
     * 哈希表
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.遍历一遍统计每个字母次数，然后再遍历一次找出最大值；
     */
    public int solution1(int[] nums) {
        Map<Integer, Integer> counts = countNums(nums);
        Map.Entry<Integer, Integer> majorEntry = null;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (majorEntry == null || entry.getValue() > majorEntry.getValue()) {
                majorEntry = entry;
            }
        }
        return majorEntry.getKey();
    }

    private Map<Integer, Integer> countNums(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            if (!counts.containsKey(num)) {
                counts.put(num, 1);
            } else {
                counts.put(num, counts.get(num) + 1);
            }
        }
        return counts;
    }


    /**
     * 排序求中位数
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(log(n))
     */
    public int solution2(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length / 2];
    }


    /**
     * 随机化
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 1.随机找出一个数，判断这个数出现的次数是否大于一半；
     */
    public int solution3(int[] nums) {
        Random random = new Random();
        int majorityCount = nums.length / 2;
        while (true) {
            int candidate = nums[randRang(random, 0, nums.length)];
            if (countOccur(nums, candidate) > majorityCount) {
                return candidate;
            }
        }
    }

    private int randRang(Random random, int min, int max) {
        return random.nextInt(max - min) + min;
    }

    private int countOccur(int[] nums, int num) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (num == nums[i]) {
                count++;
            }
        }
        return count;
    }

    /**
     * 分治
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(log(n))
     */
    public int solution4(int[] nums) {
        return majorityElement(nums, 0, nums.length - 1);
    }

    private int majorityElement(int[] nums, int l, int r) {
        // 终止条件，只有一个元素的时候
        if (l == r) {
            return nums[l];
        }

        int mid = l + (r - l) / 2;
        int left = majorityElement(nums, l, mid);
        int right = majorityElement(nums, mid + 1, r);

        // 左边右边众数相同直接返回
        if (left == right) {
            return left;
        }

        // 比较两边这这段区间中众数出现的次数，取多的那个
        // 注意这里的统计区间是[l,r]
        int leftCount = countInRange(nums, left, l, r);
        int rightCount = countInRange(nums, right, l, r);
        return leftCount > rightCount ? left : right;
    }

    private int countInRange(int[] nums, int num, int l, int r) {
        int count = 0;
        for (int i = l; i <= r; i++) {
            if (nums[i] == num) {
                count++;
            }
        }
        return count;
    }

    /**
     * Boyer-Moore投票算法
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * count一定为非负数，定义一个value记录和最终众数比较时的情况（相同+1，不同-1）；
     * 发现value和count变化是同步的，0时相等，其它时候相等或者互为相反数；
     * 最后一段中，count>0，value>0，它们的变化同步，也就是说此时比较的都是这个众数本身；
     */
    public int solution5(int[] nums) {
        int count = 0;
        Integer candidate = null;
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }

    public int solution0(int[] nums) {
        int count = 0;
        int candidate = nums[0];
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += candidate == num ? 1 : -1;
        }
        return candidate;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
