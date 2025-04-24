//两个整数之间的 汉明距离 指的是这两个数字对应二进制位不同的位置的数目。
//
// 给你两个整数 x 和 y，计算并返回它们之间的汉明距离。
//
//
//
// 示例 1：
//
//
//输入：x = 1, y = 4
//输出：2
//解释：
//1   (0 0 0 1)
//4   (0 1 0 0)
//       ↑   ↑
//上面的箭头指出了对应二进制位不同的位置。
//
//
// 示例 2：
//
//
//输入：x = 3, y = 1
//输出：1
//
//
//
//
// 提示：
//
//
// 0 <= x, y <= 2³¹ - 1
//
//
// Related Topics 位运算 👍 664 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * 解法1：语言特性
 * 解法2：移位计数
 * 解法3：Brian Kernighan 算法
 */
class Solution {
    public int hammingDistance(int x, int y) {
        return solution3(x, y);
    }

    public int solution1(int x, int y) {
        int z = x ^ y;
        return Integer.bitCount(z);
    }

    public int solution2(int x, int y) {
        int z = x ^ y;
        int count = 0;
        while (z != 0) {
            count += 1 & z;
            z >>= 1;
        }
        return count;
    }

    public int solution3(int x, int y) {
        int z = x ^ y;
        int count = 0;
        while (z != 0) {
            z &= (z - 1);
            count++;
        }
        return count;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
