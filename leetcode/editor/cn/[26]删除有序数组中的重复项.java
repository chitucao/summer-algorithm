//给你一个有序数组 nums ，请你 原地 删除重复出现的元素，使每个元素 只出现一次 ，返回删除后数组的新长度。
//
// 不要使用额外的数组空间，你必须在 原地 修改输入数组 并在使用 O(1) 额外空间的条件下完成。
//
//
//
// 说明:
//
// 为什么返回数值是整数，但输出的答案是数组呢?
//
// 请注意，输入数组是以「引用」方式传递的，这意味着在函数里修改输入数组对于调用者是可见的。
//
// 你可以想象内部操作如下:
//
//
//// nums 是以“引用”方式传递的。也就是说，不对实参做任何拷贝
//int len = removeDuplicates(nums);
//
//// 在函数里修改输入数组对于调用者是可见的。
//// 根据你的函数返回的长度, 它会打印出数组中 该长度范围内 的所有元素。
//for (int i = 0; i < len; i++) {
//    print(nums[i]);
//}
//
//
//
// 示例 1：
//
//
//输入：nums = [1,1,2]
//输出：2, nums = [1,2]
//解释：函数应该返回新的长度 2 ，并且原数组 nums 的前两个元素被修改为 1, 2 。不需要考虑数组中超出新长度后面的元素。
//
//
// 示例 2：
//
//
//输入：nums = [0,0,1,1,1,2,2,3,3,4]
//输出：5, nums = [0,1,2,3,4]
//解释：函数应该返回新的长度 5 ， 并且原数组 nums 的前五个元素被修改为 0, 1, 2, 3, 4 。不需要考虑数组中超出新长度后面的元素。
//
//
//
//
// 提示：
//
//
// 0 <= nums.length <= 3 * 10⁴
// -10⁴ <= nums[i] <= 10⁴
// nums 已按升序排列
//
//
//
// Related Topics 数组 双指针 👍 2270 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：双指针
 * 解法2：双指针 交换判断优化
 * 解法3：通用解法
 */
class Solution {
    public int removeDuplicates(int[] nums) {
        return solution0(nums);
    }

    /**
     * 双指针
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 维护一个一个已处理区间指针p和当前指针q，p只有不相等时才移动，q每次移动
     * 可以避免数组本身就是不相等的情况移动n次，q-p > 1才移动，
     */
    public int solution1(int[] nums) {
        int p = 0;
        int q = 1;
        int n = nums.length;
        while (q < n) {
            if (nums[p] != nums[q]) {
                nums[p + 1] = nums[q];
                p++;
            }
            q++;
        }
        return p + 1;
    }

    /**
     * 双指针 交换判断优化
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution2(int[] nums) {
        int p = 0;
        int q = 1;
        int n = nums.length;
        while (q < n) {
            if (nums[p] != nums[q]) {
                if (q - p > 1) {    // 交换的判断
                    nums[p + 1] = nums[q];
                }
                p++;
            }
            q++;
        }
        return p + 1;
    }

    /**
     * 通用解法
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution3(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;

        int pos = 0;
        for (int i = 0; i < n; i++) {
            // 注意这里比较的是i和i-1，和pos无关
            if (pos < 1 || nums[i] != nums[i - 1]) {
                nums[pos++] = nums[i];
            }
        }
        return pos;
    }

    public int solution0(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;
        int tail = 0;
        int i = 0;
        while (i < n) {
            if (tail < 1 || nums[i] != nums[i - 1]) {
                nums[tail++] = nums[i];
            }
            i++;
        }
        return tail;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
