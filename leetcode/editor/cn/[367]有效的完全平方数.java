//给你一个正整数 num 。如果 num 是一个完全平方数，则返回 true ，否则返回 false 。 
//
// 完全平方数 是一个可以写成某个整数的平方的整数。换句话说，它可以写成某个整数和自身的乘积。 
//
// 不能使用任何内置的库函数，如 sqrt 。 
//
// 
//
// 示例 1： 
//
// 
//输入：num = 16
//输出：true
//解释：返回 true ，因为 4 * 4 = 16 且 4 是一个整数。
// 
//
// 示例 2： 
//
// 
//输入：num = 14
//输出：false
//解释：返回 false ，因为 3.742 * 3.742 = 14 但 3.742 不是一个整数。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= num <= 2³¹ - 1 
// 
//
// Related Topics 数学 二分查找 👍 637 👎 0

/**
 * 解法1：二分查找
 * 解法2：奇数累减
 * 解法3：牛顿迭代  pf
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean isPerfectSquare(int num) {
        return solution3(num);
    }

    /**
     * 二分查找
     * 时间复杂度 O(logn)
     * 空间复杂度 O(1)
     */
    public boolean solution1(int num) {
        long left = 0, right = num;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            long sq = mid * mid;
            if (sq == num) {
                return true;
            } else if (sq < num) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }

    /**
     * 计数累减
     * 时间复杂度 O(logn)
     * 空间复杂度 O(1)
     */
    public boolean solution2(int num) {
        int odd = 1;
        while (num > 0) {
            num -= odd;
            odd += 2;
        }
        return num == 0;
    }

    /**
    * 牛顿迭代
    * 时间复杂度 O(logn)
    * 空间复杂度 O(1)
    */
    public boolean solution3(int num) {
        long x = num; //因为后面x有乘法操作,会超过int的值
        while (x * x > num) {
            x = (x + num / x) / 2;
        }
        return x * x == num;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
