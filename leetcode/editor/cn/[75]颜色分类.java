//给定一个包含红色、白色和蓝色、共 n 个元素的数组 nums ，原地对它们进行排序，使得相同颜色的元素相邻，并按照红色、白色、蓝色顺序排列。
//
// 我们使用整数 0、 1 和 2 分别表示红色、白色和蓝色。
//
//
//
//
// 必须在不使用库的sort函数的情况下解决这个问题。
//
//
//
// 示例 1：
//
//
//输入：nums = [2,0,2,1,1,0]
//输出：[0,0,1,1,2,2]
//
//
// 示例 2：
//
//
//输入：nums = [2,0,1]
//输出：[0,1,2]
//
//
//
//
// 提示：
//
//
// n == nums.length
// 1 <= n <= 300
// nums[i] 为 0、1 或 2
//
//
//
//
// 进阶：
//
//
// 你可以不使用代码库中的排序函数来解决这道题吗？
// 你能想出一个仅使用常数空间的一趟扫描算法吗？
//
// Related Topics 数组 双指针 排序 👍 1158 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：单指针
 * 解法2：双指针
 */
class Solution {
    public void sortColors(int[] nums) {
        solution0(nums);
    }

    /**
     * 单指针 两次遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 需要遍历两次，第一次交换所有的0到首部，第二次交换所有的1到首部，注意指针++
     */
    public void solution1(int[] nums) {
        int n = nums.length;
        int ptr = 0;

        // 第一次遍历交换所有的0到前面
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                swap(nums, ptr++, i);
            }
        }

        // 第二次遍历交换所有的1到前面
        for (int i = ptr; i < n; i++) {
            if (nums[i] == 1) {
                swap(nums, ptr++, i);
            }
        }
    }

    /**
     * 双指针 一次遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 定义指针p0和p1，遇到1的时候p1和i交换，并且p1++；
     * 遇到0的时候，如果p0 < p1，那么p0的位置就是1，第一次交换p0和i，i位置就是1，这个时候需要再将i和p1的位置交换，此时两个指针都向后一次
     */
    public void solution2(int[] nums) {
        int n = nums.length;
        int p0 = 0;
        int p1 = 0;

        for (int i = 0; i < n; i++) {
            // 先交换p1
            if (nums[i] == 1) {
                swap(nums, p1++, i);
            }

            if (nums[i] == 0) {
                swap(nums, p0, i);
                // 交换p0的时候，如果前面都是1，p0<p1，nums[i]会等于1，所以需要重新将nums[i]放到末尾
                if (p0 < p1) {
                    swap(nums, p1, i);
                }
                p0++;
                p1++;
            }

        }
    }

    private void swap(int[] nums, int p, int q) {
        int temp = nums[p];
        nums[p] = nums[q];
        nums[q] = temp;
    }

    public void solution0(int[] nums) {
        int n = nums.length;
        int tail0 = 0;
        int tail1 = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                swap(nums, i, tail1++);
            }

            if (nums[i] == 0) {
                swap(nums, i, tail0);
                if (tail0 < tail1) {
                    swap(nums, i, tail1);
                }
                tail0++;
                tail1++;
            }
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
