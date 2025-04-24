//把一个数组最开始的若干个元素搬到数组的末尾，我们称之为数组的旋转。
//
// 给你一个可能存在 重复 元素值的数组 numbers ，它原来是一个升序排列的数组，并按上述情形进行了一次旋转。请返回旋转数组的最小元素。例如，数组 [3
//,4,5,1,2] 为 [1,2,3,4,5] 的一次旋转，该数组的最小值为1。
//
// 示例 1：
//
//
//输入：[3,4,5,1,2]
//输出：1
//
//
// 示例 2：
//
//
//输入：[2,2,2,0,1]
//输出：0
//
//
// 注意：本题与主站 154 题相同：https://leetcode-cn.com/problems/find-minimum-in-rotated-
//sorted-array-ii/
// Related Topics 数组 二分查找 👍 528 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：二分查找
 */
class Solution {
    public int minArray(int[] numbers) {
        return solution0(numbers);
    }

    /**
     * 二分查找
     * 时间复杂度 O(log(n))  平均O(logn)，最坏情况数据所有元素相同，执行n次
     * 空间复杂度 O(1)
     * #Tip
     * 这里元素值重复的时候需要移动high-1
     */
    public int solution1(int[] numbers) {
        int low = 0;
        int high = numbers.length - 1;
        while (low < high) {
            int pivot = low + ((high - low) >> 1);
            if (numbers[pivot] < numbers[high]) {
                high = pivot;
                // 注意这里都是和high比较，相等时操作的也是high--
            } else if (numbers[pivot] > numbers[high]) {
                low = pivot + 1;
            } else {
                high--;     // 因为我们操作的low，所以缩减区间要用high
            }
        }
        return numbers[low];
    }

    public int solution0(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] < nums[r]) {
                r = mid;
            } else if (nums[mid] > nums[r]) {
                l = mid + 1;
            } else {
                r--;
            }
        }
        return nums[l];
    }
}
//leetcode submit region end(Prohibit modification and deletion)
