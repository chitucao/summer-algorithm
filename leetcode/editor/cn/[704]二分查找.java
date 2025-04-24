//给定一个 n 个元素有序的（升序）整型数组 nums 和一个目标值 target ，写一个函数搜索 nums 中的 target，如果目标值存在返回下标，否
//则返回 -1。
//
//
//示例 1:
//
// 输入: nums = [-1,0,3,5,9,12], target = 9
//输出: 4
//解释: 9 出现在 nums 中并且下标为 4
//
//
// 示例 2:
//
// 输入: nums = [-1,0,3,5,9,12], target = 2
//输出: -1
//解释: 2 不存在 nums 中因此返回 -1
//
//
//
//
// 提示：
//
//
// 你可以假设 nums 中的所有元素是不重复的。
// n 将在 [1, 10000]之间。
// nums 的每个元素都将在 [-9999, 9999]之间。
//
// Related Topics 数组 二分查找 👍 702 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：递归
 * 解法2：迭代 碰撞双指针
 */
class Solution {
    public int search(int[] nums, int target) {
        return solution0(nums, target);
    }

    /**
     * 递归
     * 时间复杂度 O(log(n))
     * 空间复杂度 O(log(n))  栈空间的大小
     */
    public int solution1(int[] nums, int target) {
        return binarySearch(nums, target, 0, nums.length - 1);
    }

    private int binarySearch(int[] nums, int target, int l, int r) {
        // 注意这里的退出条件，l=r说明可能就是该元素
        if (l > r) {
            return -1;
        }
        int mid = l + ((r - l) >> 1);
        if (nums[mid] > target) {
            return binarySearch(nums, target, l, mid - 1);
        } else if (nums[mid] < target) {
            return binarySearch(nums, target, mid + 1, r);
        } else {
            return mid;
        }
    }

    /**
     * 迭代
     * 时间复杂度 O(log(n))
     * 空间复杂度 O(1)
     */
    public int solution2(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        while (l <= r) {
            int mid = l + ((r - l) >> 1);
            if (nums[mid] > target) {
                r = mid - 1;
            } else if (nums[mid] < target) {
                l = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    public int solution0(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] > target) {
                r = mid - 1;
            } else if (nums[mid] < target) {
                l = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
