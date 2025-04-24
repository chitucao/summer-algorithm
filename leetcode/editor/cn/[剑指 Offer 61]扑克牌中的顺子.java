//从若干副扑克牌中随机抽 5 张牌，判断是不是一个顺子，即这5张牌是不是连续的。2～10为数字本身，A为1，J为11，Q为12，K为13，而大、小王为 0 ，
//可以看成任意数字。A 不能视为 14。 
//
// 
//
// 示例 1: 
//
// 
//输入: [1,2,3,4,5]
//输出: True 
//
// 
//
// 示例 2: 
//
// 
//输入: [0,0,1,2,5]
//输出: True 
//
// 
//
// 限制： 
//
// 数组长度为 5 
//
// 数组的数取值为 [0, 13] . 
// Related Topics 数组 排序 👍 206 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.HashSet;

/**
 * 解法1：遍历+HashSet去重
 * 解法2：遍历+排序
 */
class Solution {
    public boolean isStraight(int[] nums) {
        return solution1(nums);
    }

    /**
     * 遍历+HashSet去重
     * 时间复杂度 O(n) = O(1)
     * 空间复杂度 O(n) = O(1)
     * <p>
     * 思路
     * 1.满足大小王以外所有牌不重复；
     * 2.满足最大值和最小值相差不超过5；
     */
    public boolean solution1(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int max = 0;
        int min = 14;
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (num == 0) {
                continue;
            }
            if (!set.add(num)) {
                return false;
            }
            max = Math.max(max, num);
            min = Math.min(min, num);
        }
        return max - min < 5;
    }

    /**
     * 遍历+排序
     * 时间复杂度 O(nlog(n)) O(1)
     * 空间复杂度 O(n)   O(1)
     * #思路
     * 1.排序，然后遍历找到第一个非0的位置；
     * 2.依次判断非0元素和后续元素是否相等，判断重复性；
     * 3.判断第一个非0元素和最后一个元素的大小差值是否小于5；
     */
    public boolean solution2(int[] nums) {
        Arrays.sort(nums);
        int joker = 0;
        for (int i = 0; i < 4; i++) {
            if (nums[i] == 0) {
                joker++;
            } else if (nums[i] == nums[i + 1]) {
                return false;
            }
        }
        return nums[4] - nums[joker] < 5;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
