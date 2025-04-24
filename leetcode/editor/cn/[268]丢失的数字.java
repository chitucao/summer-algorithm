//给定一个包含 [0, n] 中 n 个数的数组 nums ，找出 [0, n] 这个范围内没有出现在数组中的那个数。
//
//
//
//
//
//
// 示例 1：
//
//
//输入：nums = [3,0,1]
//输出：2
//解释：n = 3，因为有 3 个数字，所以所有的数字都在范围 [0,3] 内。2 是丢失的数字，因为它没有出现在 nums 中。
//
// 示例 2：
//
//
//输入：nums = [0,1]
//输出：2
//解释：n = 2，因为有 2 个数字，所以所有的数字都在范围 [0,2] 内。2 是丢失的数字，因为它没有出现在 nums 中。
//
// 示例 3：
//
//
//输入：nums = [9,6,4,2,3,5,7,0,1]
//输出：8
//解释：n = 9，因为有 9 个数字，所以所有的数字都在范围 [0,9] 内。8 是丢失的数字，因为它没有出现在 nums 中。
//
// 示例 4：
//
//
//输入：nums = [0]
//输出：1
//解释：n = 1，因为有 1 个数字，所以所有的数字都在范围 [0,1] 内。1 是丢失的数字，因为它没有出现在 nums 中。
//
//
//
// 提示：
//
//
// n == nums.length
// 1 <= n <= 10⁴
// 0 <= nums[i] <= n
// nums 中的所有数字都 独一无二
//
//
//
//
// 进阶：你能否实现线性时间复杂度、仅使用额外常数空间的算法解决此问题?
//
// Related Topics 位运算 数组 哈希表 数学 二分查找 排序 👍 678 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.HashSet;

/**
 * 解法1：排序
 * 解法2：哈希集合
 * 解法3：异或运算   pf
 * 解法4：数学    pf
 */
class Solution {
    public int missingNumber(int[] nums) {
        return solution4(nums);
    }

    /**
     * 排序
     * 时间复杂度 O(nlogn)
     * 空间复杂度 O(logn)
     */
    public int solution1(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        for (int i = 0; i < n; i++) {
            if (nums[i] != i) {
                return i;
            }
        }
        return n;
    }

    /**
     * 哈希集合
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public int solution2(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for (int i = 0; i <= n; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 异或运算
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution3(int[] nums) {
        int n = nums.length;

        int ans = 0;
        for (int num : nums) {
            ans ^= num;
        }
        for (int i = 0; i <= n; i++) {
            ans ^= i;
        }
        return ans;
    }

    /**
     * 数学
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution4(int[] nums) {
        int n = nums.length;
        int targetSum = n * (n + 1) / 2;
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return targetSum - sum;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
