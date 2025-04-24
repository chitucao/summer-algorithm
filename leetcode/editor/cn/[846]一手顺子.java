//Alice 手中有一把牌，她想要重新排列这些牌，分成若干组，使每一组的牌数都是 groupSize ，并且由 groupSize 张连续的牌组成。 
//
// 给你一个整数数组 hand 其中 hand[i] 是写在第 i 张牌，和一个整数 groupSize 。如果她可能重新排列这些牌，返回 true ；否则，
//返回 false 。 
//
// 
//
// 
// 
//
// 示例 1： 
//
// 
//输入：hand = [1,2,3,6,2,3,4,7,8], groupSize = 3
//输出：true
//解释：Alice 手中的牌可以被重新排列为 [1,2,3]，[2,3,4]，[6,7,8]。 
//
// 示例 2： 
//
// 
//输入：hand = [1,2,3,4,5], groupSize = 4
//输出：false
//解释：Alice 手中的牌无法被重新排列成几个大小为 4 的组。 
//
// 
//
// 提示： 
//
// 
// 1 <= hand.length <= 10⁴ 
// 0 <= hand[i] <= 10⁹ 
// 1 <= groupSize <= hand.length 
// 
//
// 
//
// 注意：此题目与 1296 重复：https://leetcode-cn.com/problems/divide-array-in-sets-of-k-
//consecutive-numbers/ 
// Related Topics 贪心 数组 哈希表 排序 👍 206 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 解法1：贪心
 */
class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        return solution1(hand, groupSize);
    }

    /**
     * 贪心
     * 时间复杂度 O(nlog(n)) 排序O(nlogn)
     * 空间复杂度 O(n)
     * #思路
     * 1.对于groupSize作除运算，如果除不尽则直接返回false；
     * 2.排序
     * 3.使用一个HashMap记录每个元素出现的次数，解决重复的情况；
     * 4.遍历所有元素，判断相邻元素是否都存在，并且移除；
     */
    public boolean solution1(int[] hand, int groupSize) {
        int n = hand.length;
        if (hand == null || n == 0) {
            return true;
        }
        if (n % groupSize != 0) {
            return false;
        }

        Arrays.sort(hand);

        Map<Integer, Integer> map = new HashMap<>();
        for (int num : hand) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int num : hand) {
            if (!map.containsKey(num)) {
                continue;
            }
            for (int i = 0; i < groupSize; i++) {
                int j = num + i;
                if (!map.containsKey(j)) {
                    return false;
                }
                map.put(j, map.get(j) - 1);
                if (map.get(j) == 0) {
                    map.remove(j);
                }
            }
        }

        return true;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
