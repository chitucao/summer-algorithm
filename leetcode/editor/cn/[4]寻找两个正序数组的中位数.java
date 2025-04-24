//给定两个大小分别为 m 和 n 的正序（从小到大）数组 nums1 和 nums2。请你找出并返回这两个正序数组的 中位数 。
//
// 算法的时间复杂度应该为 O(log (m+n)) 。
//
//
//
// 示例 1：
//
//
//输入：nums1 = [1,3], nums2 = [2]
//输出：2.00000
//解释：合并数组 = [1,2,3] ，中位数 2
//
//
// 示例 2：
//
//
//输入：nums1 = [1,2], nums2 = [3,4]
//输出：2.50000
//解释：合并数组 = [1,2,3,4] ，中位数 (2 + 3) / 2 = 2.5
//
//
// 示例 3：
//
//
//输入：nums1 = [0,0], nums2 = [0,0]
//输出：0.00000
//
//
// 示例 4：
//
//
//输入：nums1 = [], nums2 = [1]
//输出：1.00000
//
//
// 示例 5：
//
//
//输入：nums1 = [2], nums2 = []
//输出：2.00000
//
//
//
//
// 提示：
//
//
// nums1.length == m
// nums2.length == n
// 0 <= m <= 1000
// 0 <= n <= 1000
// 1 <= m + n <= 2000
// -10⁶ <= nums1[i], nums2[i] <= 10⁶
//
// Related Topics 数组 二分查找 分治 👍 4957 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：双指针
 * 解法2：二分查找
 */
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        return solution0(nums1, nums2);
    }

    /**
     * 双指针
     * 时间复杂度 O(m+n)
     * 空间复杂度 O(1)
     */
    public double solution1(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;

        int len = m + n;

        int left = 0, right = 0;
        int lIdx = 0, rIdx = 0;

        for (int i = 0; i <= len / 2; i++) {
            left = right;

            if (lIdx < m && (rIdx >= n || nums1[lIdx] < nums2[rIdx])) {
                right = nums1[lIdx++];
            } else {
                right = nums2[rIdx++];
            }
        }

        if ((len & 1) == 0) {
            return (left + right) / 2.0;
        } else {
            return right;
        }

    }


    /**
     * 二分查找
     * 时间复杂度 O(log(m+n)) 初始k长度 (m+n)/2，每次减少一半
     * 空间复杂度 O(1)
     * <p>
     * #思路
     */
    public double solution2(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int len2 = nums2.length;
        int totalLength = len1 + len2;
        if (totalLength % 2 == 1) {
            int midIndex = totalLength / 2;
            double midian = getKthElement(nums1, nums2, midIndex + 1);
            return midian;
        } else {
            int midIndex1 = totalLength / 2 - 1;
            int midIndex2 = totalLength / 2;
            double midian = (getKthElement(nums1, nums2, midIndex1 + 1) + getKthElement(nums1, nums2, midIndex2 + 1)) / 2.0;
            return midian;
        }
    }

    private double getKthElement(int[] nums1, int[] nums2, int k) {
        int len1 = nums1.length;
        int len2 = nums2.length;
        int index1 = 0;
        int index2 = 0;

        // while循环配合两个终止条件
        while (true) {

            // 1.其中一个数组为空的情况，直接返回另外一个数组中第k小的数
            if (index1 == len1) {
                return nums2[index2 + k - 1];
            }
            if (index2 == len2) {
                return nums1[index1 + k - 1];
            }
            // 2.如果k=1，直接返回两个数组首元素的最小值
            if (k == 1) {
                return Math.min(nums1[index1], nums2[index2]);
            }

            // 各取两边的中位数进行比较
            int half = k / 2;
            int newIndex1 = Math.min(index1 + half, len1) - 1;        // 防止超过数组长度
            int newIndex2 = Math.min(index2 + half, len2) - 1;
            int pivot1 = nums1[newIndex1];
            int pivot2 = nums2[newIndex2];
            if (pivot1 <= pivot2) {
                // 我们必须根据排除数的个数减少 k 的值，而不能直接将 k 减去 k/2
                k -= newIndex1 - index1 + 1;    // 去除其中小的一半  其实就是 k = k - k/2;
                index1 = newIndex1 + 1;         // 更新到新的位置
            } else {
                k -= newIndex2 - index2 + 1;
                index2 = newIndex2 + 1;
            }
        }
    }

    public double solution0(int[] nums1, int[] nums2) {
        int sumLen = nums1.length + nums2.length;
        if (sumLen % 2 == 1) {
            int mid = sumLen / 2 + 1;
            return findKth(nums1, nums2, mid);
        } else {
            int mid1 = sumLen / 2;
            int mid2 = sumLen / 2 + 1;
            return (findKth(nums1, nums2, mid1) + findKth(nums1, nums2, mid2)) / 2.0;
        }
    }

    private int findKth(int[] nums1, int[] nums2, int k) {
        int m = nums1.length;
        int n = nums2.length;

        int idx1 = 0;
        int idx2 = 0;
        while (true) {
            if (idx1 == m) {
                return nums2[idx2 + k - 1];
            }
            if (idx2 == n) {
                return nums1[idx1 + k - 1];
            }
            if (k == 1) {
                return Math.min(nums1[idx1], nums2[idx2]);
            }

            int half = k / 2;
            int newIdx1 = Math.min(m, idx1 + half) - 1;
            int newIdx2 = Math.min(n, idx2 + half) - 1;
            int num1 = nums1[newIdx1];
            int num2 = nums2[newIdx2];
            if (num1 < num2) {
                k -= newIdx1 - idx1 + 1;
                idx1 = newIdx1 + 1;
            } else {
                k -= newIdx2 - idx2 + 1;
                idx2 = newIdx2 + 1;
            }
        }
    }


}
//leetcode submit region end(Prohibit modification and deletion)
