//一个整型数组 nums 里除两个数字之外，其他数字都出现了两次。请写程序找出这两个只出现一次的数字。要求时间复杂度是O(n)，空间复杂度是O(1)。 
//
// 
//
// 示例 1： 
//
// 输入：nums = [4,1,4,6]
//输出：[1,6] 或 [6,1]
// 
//
// 示例 2： 
//
// 输入：nums = [1,2,10,4,1,4,3,3]
//输出：[2,10] 或 [10,2] 
//
// 
//
// 限制： 
//
// 
// 2 <= nums.length <= 10000 
// 
//
// 
// Related Topics 位运算 数组 👍 548 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：哈希
 * 解法2：分组异或 PF
 */
class Solution {
    public int[] singleNumbers(int[] nums) {
        return solution1(nums);
    }

    /**
     * 分组异或
     * 1.时间复杂度 O(n)
     * 2.空间复杂度 O(1)
     * #思路
     * 1.利用异或的性质找到两个不同数的异或结果z;
     * -a.一个数和0异或等于他本身；
     * -b.一个数和本身异或等于0；
     * 2.找到z中二进制中第一个1的位置，得到数字m，表示这两个数在这一位不相等,即m和这两个数异或的结果坑定是不相等的；
     * 3.将所有的数字和m进行&操作，两个不同的数会被分到不同的组里，相同的数会在同一组里，分别异或，最终得到两个不同的数；
     * 注意位运算的优先级比等于==操作的优先级低，所以需要比较前运算需要家上括号
     */
    public int[] solution1(int[] nums) {
        int z = 0;
        for (int num : nums) {
            z ^= num;
        }

        // 找到z中第一个1的位置
        int m = 1;
        while ((m & z) == 0) {
            m <<= 1;
        }

        int a = 0;
        int b = 0;
        for (int num : nums) {
            if ((num & m) != 0) {   // 通过与操作区分不同的数（不同位数的1，0和1与操作的结果是不一样的）
                a ^= num;
            } else {
                b ^= num;
            }
        }
        return new int[]{a, b};
    }


}
//leetcode submit region end(Prohibit modification and deletion)
