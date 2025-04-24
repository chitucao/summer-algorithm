//整数数组的一个 排列 就是将其所有成员以序列或线性顺序排列。
//
//
// 例如，arr = [1,2,3] ，以下这些都可以视作 arr 的排列：[1,2,3]、[1,3,2]、[3,1,2]、[2,3,1] 。
//
//
// 整数数组的 下一个排列 是指其整数的下一个字典序更大的排列。更正式地，如果数组的所有排列根据其字典顺序从小到大排列在一个容器中，那么数组的 下一个排列 就
//是在这个有序容器中排在它后面的那个排列。如果不存在下一个更大的排列，那么这个数组必须重排为字典序最小的排列（即，其元素按升序排列）。
//
//
// 例如，arr = [1,2,3] 的下一个排列是 [1,3,2] 。
// 类似地，arr = [2,3,1] 的下一个排列是 [3,1,2] 。
// 而 arr = [3,2,1] 的下一个排列是 [1,2,3] ，因为 [3,2,1] 不存在一个字典序更大的排列。
//
//
// 给你一个整数数组 nums ，找出 nums 的下一个排列。
//
// 必须 原地 修改，只允许使用额外常数空间。
//
//
//
// 示例 1：
//
//
//输入：nums = [1,2,3]
//输出：[1,3,2]
//
//
// 示例 2：
//
//
//输入：nums = [3,2,1]
//输出：[1,2,3]
//
//
// 示例 3：
//
//
//输入：nums = [1,1,5]
//输出：[1,5,1]
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 100
// 0 <= nums[i] <= 100
//
// Related Topics 数组 双指针 👍 1554 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：两遍扫描
 */
class Solution {
    public void nextPermutation(int[] nums) {
        solution1(nums);
    }

    /**
     * 两遍扫描
     * 时间复杂度 O(n)   最多需要两次扫描和一次反转
     * 空间复杂度 O(1)
     * #思路
     * 1.字典序  首先从右向左找到左邻小于右邻的数（相邻升序） 左侧记为i；
     * 2.从右向左找到第一个大于i位置的数j，交换i和j的位置；
     * 3.对i+1和后面的元素进行从小到大排序，其实默认是从大大小，只要反转一下就好（双指针）；
     * 4.如果第1步找不到左邻小于友邻的数，说明已经是最大的那个排列，也只要反转一下就好；
     */
    public void solution1(int[] nums) {
        // 从右向左，找到相邻升序元素 i
        int i = nums.length - 2;    // 注意这里比较i和i+1两个元素，默认从len-2开始
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        if (i >= 0) {
            // 找到右侧第一个最小元素
            int j = nums.length - 1;
            while (j >= 0 && nums[i] >= nums[j]) {
                j--;
            }
            swap(nums, i, j);
        }
        
        // 将i+1到length-1的元素升序排列，其实是降序的，所以只需要反转一下
        reverse(nums, i + 1);
    }

    private void reverse(int[] nums, int start) {
        int left = start;
        int right = nums.length - 1;
        while (left < right) {
            swap(nums, left, right);
            left++;
            right--;
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
