//在一个数组 nums 中除一个数字只出现一次之外，其他数字都出现了三次。请找出那个只出现一次的数字。 
//
// 
//
// 示例 1： 
//
// 输入：nums = [3,4,3,3]
//输出：4
// 
//
// 示例 2： 
//
// 输入：nums = [9,1,7,9,7,9,7]
//输出：1 
//
// 
//
// 限制： 
//
// 
// 1 <= nums.length <= 10000 
// 1 <= nums[i] < 2^31 
// 
//
// 
// Related Topics 位运算 数组 👍 282 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：有限状态自动机
 * 解法2：遍历统计
 *
 * #Plus
 * 对应leetcode 260
 */
class Solution {
    public int singleNumber(int[] nums) {
        return solution2(nums);
    }

    /**
     * 有限状态自动机
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 数字的二级制各位数相加状态转移
     */
    public int solution1(int[] nums) {
        int ones = 0;
        int twos = 0;
        for (int num : nums) {
            ones = ones ^ num & ~twos;
            twos = twos ^ num & ~ones;
        }
        return ones;
    }

    /**
     * 遍历统计
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 1.统计每个数字在32位二进制上对应位置上1的数量；（最后一位&1，向右偏移）
     * 2.对最终的统计数组取模，将二进制转换成十进制数字；（当前数字左移，统计数组从左向右取模后|上当前元素）
     */
    public int solution2(int[] nums) {
        int[] counts = new int[32];
        // 统计每个数在counts对应位置上的二进制1的数量
        for (int num : nums) {
            for (int j = 0; j < 32; j++) {
                counts[j] += num & 1;
                num >>= 1;
            }
        }
        // 将二级制转换成十进制数字
        int res = 0;
        int mod = 3;
        for (int i = 0; i < 32; i++) {
            res <<= 1;
            res |= counts[31 - i] % mod;
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
