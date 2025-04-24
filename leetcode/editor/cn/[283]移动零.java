//给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
//
// 请注意 ，必须在不复制数组的情况下原地对数组进行操作。
//
//
//
// 示例 1:
//
//
//输入: nums = [0,1,0,3,12]
//输出: [1,3,12,0,0]
//
//
// 示例 2:
//
//
//输入: nums = [0]
//输出: [0]
//
//
//
// 提示:
//
//
//
// 1 <= nums.length <= 10⁴
// -2³¹ <= nums[i] <= 2³¹ - 1
//
//
//
//
// 进阶：你能尽量减少完成的操作次数吗？
//
// Related Topics 数组 双指针 👍 1792 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：双指针
 */
class Solution {
    public void moveZeroes(int[] nums) {
        solution0(nums);
    }

    /**
     * 双指针
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 找到不为零的元素放到已处理区间；
     * 左指针为已处理区间，也就是不为零的元素的末尾，从右边找到不为零的元素放到左边区间，有点类似于快排的分区过程
     */
    public void solution1(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }

        int n = nums.length;
        int tail = 0;  // 指向已处理区间的末尾
        int i = 0;  // 指向待处理的元素
        while (i < n) {
            if (nums[i] != 0) {
                swap(nums, tail, i);
                tail++;
            }
            i++;
        }
    }

    private void swap(int[] nums, int p, int q) {
        int temp = nums[p];
        nums[p] = nums[q];
        nums[q] = temp;
    }

    public void solution0(int[] nums) {
        if (nums == null || nums.length == 0) {
            return;
        }
        int n = nums.length;
        int i = 0;
        int tail = 0;
        while (i < n) {
            if (nums[i] != 0) {
                swap(nums, i, tail++);
            }
            i++;
        }
        return;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
