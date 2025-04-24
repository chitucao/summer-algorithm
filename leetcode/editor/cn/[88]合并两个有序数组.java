//给你两个按 非递减顺序 排列的整数数组 nums1 和 nums2，另有两个整数 m 和 n ，分别表示 nums1 和 nums2 中的元素数目。
//
// 请你 合并 nums2 到 nums1 中，使合并后的数组同样按 非递减顺序 排列。
//
// 注意：最终，合并后数组不应由函数返回，而是存储在数组 nums1 中。为了应对这种情况，nums1 的初始长度为 m + n，其中前 m 个元素表示应合并
//的元素，后 n 个元素为 0 ，应忽略。nums2 的长度为 n 。
//
//
//
// 示例 1：
//
//
//输入：nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
//输出：[1,2,2,3,5,6]
//解释：需要合并 [1,2,3] 和 [2,5,6] 。
//合并结果是 [1,2,2,3,5,6] ，其中斜体加粗标注的为 nums1 中的元素。
//
//
// 示例 2：
//
//
//输入：nums1 = [1], m = 1, nums2 = [], n = 0
//输出：[1]
//解释：需要合并 [1] 和 [] 。
//合并结果是 [1] 。
//
//
// 示例 3：
//
//
//输入：nums1 = [0], m = 0, nums2 = [1], n = 1
//输出：[1]
//解释：需要合并的数组是 [] 和 [1] 。
//合并结果是 [1] 。
//注意，因为 m = 0 ，所以 nums1 中没有元素。nums1 中仅存的 0 仅仅是为了确保合并结果可以顺利存放到 nums1 中。
//
//
//
//
// 提示：
//
//
// nums1.length == m + n
// nums2.length == n
// 0 <= m, n <= 200
// 1 <= m + n <= 200
// -10⁹ <= nums1[i], nums2[j] <= 10⁹
//
//
//
//
// 进阶：你可以设计实现一个时间复杂度为 O(m + n) 的算法解决此问题吗？
// Related Topics 数组 双指针 排序 👍 1189 👎 0


import javax.xml.crypto.Data;
import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * 解法1：合并两个数组后应用快排
 * 解法2：顺序双指针
 * 解法3：逆序双指针
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        solution0(nums1, m, nums2, n);
    }

    /**
     * 将nums2合并到nums1后调用快排
     * 时间复杂度 O((m+n)log(m+n))  快排的时间复杂度
     * 空间复杂度 O(log(m+n))       快排的空间复杂度
     */
    public void solution1(int[] nums1, int m, int[] nums2, int n) {
        for (int i = 0; i < n; i++) {
            nums1[i + m] = nums2[i];
        }
        Arrays.sort(nums1);
    }

    /**
     * 顺序双指针
     * 时间复杂度 O(m+n) 循环次数
     * 空间复杂度 O(m+n) 额外的sorted数组
     * #思路
     * 1.维护两个数组的起始指针（从前向后），比较两个指针位置的数字大小，选择较小的数字加入排序数组
     * 2.这里需要使用一个临时数组，第一个数组的起始位置是有元素的
     */
    public void solution2(int[] nums1, int m, int[] nums2, int n) {
        int i = 0;
        int j = 0;
        int cur;
        int sorted[] = new int[m + n];
        while (i < m || j < n) {
            // 其中一个数组遍历完
            if (i == m) {
                cur = nums2[j++];
            } else if (j == n) {
                cur = nums1[i++];
            } else if (nums1[i] < nums2[j]) {
                cur = nums1[i++];
            } else {
                cur = nums2[j++];
            }
            sorted[i + j - 1] = cur;
        }
        for (int k = 0; k < m + n; k++) {
            nums1[k] = sorted[k];
        }
    }

    /**
     * 逆序双指针
     * 时间复杂度O(m+n)
     * 空间复杂度O(1)
     * #思路
     * 从后向前维护两个数组的指针，比较较大的元素进入偏移
     */
    public void solution3(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int tail = m + n - 1;
        int cur;
        while (i >= 0 || j >= 0) {
            if (i == -1) {      // 注意是-1
                cur = nums2[j--];
            } else if (j == -1) {
                cur = nums1[i--];
            } else if (nums1[i] > nums2[j]) {
                cur = nums1[i--];
            } else {
                cur = nums2[j--];
            }
            nums1[tail--] = cur;
        }

    }

    public void solution0(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int tail = m + n - 1;
        int cur;
        while (i >= 0 || j >= 0) {
            if (i == -1) {
                cur = nums2[j--];
            } else if (j == -1) {
                cur = nums1[i--];
            } else if (nums1[i] > nums2[j]) {
                cur = nums1[i--];
            } else {
                cur = nums2[j--];
            }
            nums1[tail--] = cur;
        }
    }

}
//leetcode submit region end(Prohibit modification and deletion)
