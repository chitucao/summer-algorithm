//给定一个整数数组 nums，其中恰好有两个元素只出现一次，其余所有元素均出现两次。 找出只出现一次的那两个元素。你可以按 任意顺序 返回答案。
//
//
//
// 进阶：你的算法应该具有线性时间复杂度。你能否仅使用常数空间复杂度来实现？
//
//
//
// 示例 1：
//
//
//输入：nums = [1,2,1,3,2,5]
//输出：[3,5]
//解释：[5, 3] 也是有效的答案。
//
//
// 示例 2：
//
//
//输入：nums = [-1,0]
//输出：[-1,0]
//
//
// 示例 3：
//
//
//输入：nums = [0,1]
//输出：[1,0]
//
//
// 提示：
//
//
// 2 <= nums.length <= 3 * 10⁴
// -2³¹ <= nums[i] <= 2³¹ - 1
// 除两个只出现一次的整数外，nums 中的其他数字都出现两次
//
// Related Topics 位运算 数组 👍 582 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：分组异或
 */
class Solution {
    public int[] singleNumber(int[] nums) {
        return solution2(nums);
    }

    /**
     * 分组异或
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1、所有数字异或，最终两个不同的数字异或一定不为0；
     * 2、通过和1与运算找到末尾第一个1的位置，也就是两个数不同的位置，得到一个mask；
     * 3、遍历数组和这个mask进行与操作，将0和1分为两个不同的部分，最后得到两个数字；
     */
    public int[] solution1(int[] nums) {
        int z = 0;
        for (int num : nums) {
            z ^= num;
        }

        // 找出从左到右第一个1的位置
        int m = 1;
        while ((m & z) == 0) {
            m <<= 1;
        }

        int a = 0;
        int b = 0;
        for (int num : nums) {
            if ((num & m) == 0) {
                a ^= num;
            } else {
                b ^= num;
            }
        }
        return new int[] { a, b };
    }

    public int[] solution2(int[] nums) {
        int x = 0;
        for (int num : nums) {
            x ^= num;
        }

        // int最小值是 1000000000....
        int d = x == Integer.MIN_VALUE ? x : x & (-x);

        int a = 0;
        int b = 0;
        for (int num : nums) {
            if ((num & d) == 0) {
                a ^= num;
            } else {
                b ^= num;
            }
        }
        return new int[] { a, b };
    }

    public int[] solution0(int[] nums) {
        int diff = 0;
        for (int num : nums) {
            diff ^= num;
        }
        int mask = 1;
        while ((mask & diff) == 0) {
            mask <<= 1;
        }

        int a = 0;
        int b = 0;
        for (int num : nums) {
            if ((num & mask) == 0) {
                a ^= num;
            } else {
                b ^= num;
            }
        }
        return new int[] { a, b };
    }
}
//leetcode submit region end(Prohibit modification and deletion)
