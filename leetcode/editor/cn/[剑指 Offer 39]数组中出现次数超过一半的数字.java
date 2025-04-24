//数组中有一个数字出现的次数超过数组长度的一半，请找出这个数字。 
//
// 
//
// 你可以假设数组是非空的，并且给定的数组总是存在多数元素。 
//
// 
//
// 示例 1: 
//
// 输入: [1, 2, 3, 2, 2, 2, 5, 4, 2]
//输出: 2 
//
// 
//
// 限制： 
//
// 1 <= 数组长度 <= 50000 
//
// 
//
// 注意：本题与主站 169 题相同：https://leetcode-cn.com/problems/majority-element/ 
//
// 
// Related Topics 数组 哈希表 分治 计数 排序 👍 246 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * 解法1：哈希表统计
 * 解法2：排序求中位数
 * 解法3：随机化
 * 解法4：分治
 * 解法5：Boyer-Moore投票算法
 */
class Solution {
    public int majorityElement(int[] nums) {
        return solution4(nums);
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
}
//leetcode submit region end(Prohibit modification and deletion)
