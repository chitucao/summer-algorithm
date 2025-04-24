//整数数组 nums 按升序排列，数组中的值 互不相同 。
//
// 在传递给函数之前，nums 在预先未知的某个下标 k（0 <= k < nums.length）上进行了 旋转，使数组变为 [nums[k], nums[
//k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]（下标 从 0 开始 计数）。例如， [0,1,2
//,4,5,6,7] 在下标 3 处经旋转后可能变为 [4,5,6,7,0,1,2] 。
//
// 给你 旋转后 的数组 nums 和一个整数 target ，如果 nums 中存在这个目标值 target ，则返回它的下标，否则返回 -1 。
//
//
//
// 示例 1：
//
//
//输入：nums = [4,5,6,7,0,1,2], target = 0
//输出：4
//
//
// 示例 2：
//
//
//输入：nums = [4,5,6,7,0,1,2], target = 3
//输出：-1
//
// 示例 3：
//
//
//输入：nums = [1], target = 0
//输出：-1
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 5000
// -10^4 <= nums[i] <= 10^4
// nums 中的每个值都 独一无二
// 题目数据保证 nums 在预先未知的某个下标上进行了旋转
// -10^4 <= target <= 10^4
//
//
//
//
// 进阶：你可以设计一个时间复杂度为 O(log n) 的解决方案吗？
// Related Topics 数组 二分查找 👍 1637 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：二分查找
 */
class Solution {
    public int search(int[] nums, int target) {
        return solution0(nums, target);
    }

    /**
     * 时间复杂度 O(log(n))  每次可以排除一半的区间
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 二分查找，先根据中点和左端点的关系确定左边有序还是右边有序，然后判断target是否落在该区间上；
     * 某侧有序并且数据落在该侧，可以在该区间查找，否则落在另一侧，也是按照mid分成两侧；
     */
    private int solution1(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {     // 注意确定一个元素，这里是可以等于
            int mid = left + ((right - left) >> 1);
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] >= nums[left]) {   // 注意这里是和左边比较,并且是大于等于
                // 说明有序的区间在左边
                if (target >= nums[left] && target < nums[mid]) {   // 注意这里没有等于
                    right = mid - 1;    // 就左边区间
                } else {
                    left = mid + 1;     // 超出左边区间
                }
            } else {
                // 说明有序的区间在右边
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;     // 就在右边区间
                } else {
                    right = mid - 1;    // 超出右边区间
                }
            }
        }
        return -1;
    }

    public int solution0(int[] nums, int target) {
        int n = nums.length;
        int l = 0;
        int r = n - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] >= nums[l]) {
                if (target >= nums[l] && target < nums[mid]) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[r]) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
        }
        return -1;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
