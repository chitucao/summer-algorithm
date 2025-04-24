//已知一个长度为 n 的数组，预先按照升序排列，经由 1 到 n 次 旋转 后，得到输入数组。例如，原数组 nums = [0,1,2,4,5,6,7] 在变
//化后可能得到：
//
// 若旋转 4 次，则可以得到 [4,5,6,7,0,1,2]
// 若旋转 7 次，则可以得到 [0,1,2,4,5,6,7]
//
//
// 注意，数组 [a[0], a[1], a[2], ..., a[n-1]] 旋转一次 的结果为数组 [a[n-1], a[0], a[1], a[2],
//..., a[n-2]] 。
//
// 给你一个元素值 互不相同 的数组 nums ，它原来是一个升序排列的数组，并按上述情形进行了多次旋转。请你找出并返回数组中的 最小元素 。
//
//
//
// 示例 1：
//
//
//输入：nums = [3,4,5,1,2]
//输出：1
//解释：原数组为 [1,2,3,4,5] ，旋转 3 次得到输入数组。
//
//
// 示例 2：
//
//
//输入：nums = [4,5,6,7,0,1,2]
//输出：0
//解释：原数组为 [0,1,2,4,5,6,7] ，旋转 4 次得到输入数组。
//
//
// 示例 3：
//
//
//输入：nums = [11,13,15,17]
//输出：11
//解释：原数组为 [11,13,15,17] ，旋转 4 次得到输入数组。
//
//
//
//
// 提示：
//
//
// n == nums.length
// 1 <= n <= 5000
// -5000 <= nums[i] <= 5000
// nums 中的所有整数 互不相同
// nums 原来是一个升序排序的数组，并进行了 1 至 n 次旋转
//
// Related Topics 数组 二分查找 👍 665 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：二分查找
 *
 * @other 存在重复元素 [剑指 Offer 11]旋转数组的最小数字
 */
class Solution {
    public int findMin(int[] nums) {
        return solution0(nums);
    }

    /**
     * 二分查找
     * 时间复杂度 O(log(n))
     * 空间复杂度 O(1)
     * #思路
     * 1.优先和high位置的元素比较，high减少一半；
     * 2.low是每次+1；
     * #Tip
     * 因为不存在重复元素的情况，所以不需要考虑high-1
     * 这里最终取的元素是low
     * <p>
     * 左右不对称，偏向左找
     * <p>
     * 注意
     * 1.循环条件l < r
     * 2.判断条件 nums[mid] < nums[r] r = mid
     * 3.返回值 l
     */
    public int solution1(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        while (low < high) {
            int mid = low + ((high - low) >> 1);
            if (nums[mid] < nums[high]) {   // 右区间有序，并且最小值在左区间
                high = mid;     // 注意这里不是mid-1
            } else {
                low = mid + 1;          // 左区间有序，并且最小值在右区间
            }
        }
        // 注意这里是求值不是求索引
        return nums[low];   // 最小值操作和返回的都是low
    }

    public int solution0(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] < nums[r]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return nums[l];
    }


}
//leetcode submit region end(Prohibit modification and deletion)
