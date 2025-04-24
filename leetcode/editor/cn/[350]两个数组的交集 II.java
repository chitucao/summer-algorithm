//给定两个数组，编写一个函数来计算它们的交集。
//
//
//
// 示例 1：
//
// 输入：nums1 = [1,2,2,1], nums2 = [2,2]
//输出：[2,2]
//
//
// 示例 2:
//
// 输入：nums1 = [4,9,5], nums2 = [9,4,9,8,4]
//输出：[4,9]
//
//
//
// 说明：
//
//
// 输出结果中每个元素出现的次数，应与元素在两个数组中出现次数的最小值一致。
// 我们可以不考虑输出结果的顺序。
//
//
// 进阶：
//
//
// 如果给定的数组已经排好序呢？你将如何优化你的算法？
// 如果 nums1 的大小比 nums2 小很多，哪种方法更优？
// 如果 nums2 的元素存储在磁盘上，内存是有限的，并且你不能一次加载所有的元素到内存中，你该怎么办？
//
// Related Topics 数组 哈希表 双指针 二分查找 排序 👍 560 👎 0

import com.sun.javaws.util.JNLPUtils;

import java.lang.annotation.Target;
import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：哈希映射
 * 解法2：排序双指针
 */
class Solution {

    public int[] intersect(int[] nums1, int[] nums2) {
        return solution2(nums1, nums2);
    }

    /**
     * 哈希映射
     * 时间复杂度 O(m+n)
     * 空间复杂度 O(min(m,n))  这里选择长度较小数组的组装hashmap，减少空间复杂度
     * #思路
     * 两次遍历，遍历较小的长度加入hashmap，然后遍历较长的判断是否包含
     */
    private int[] solution1(int[] nums1, int[] nums2) {
        if (nums2.length < nums1.length) {
            return solution1(nums2, nums1);
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int[] res = new int[nums1.length];
        int index = 0;
        for (int num : nums2) {
            if (map.containsKey(num)) {
                res[index++] = num;
                map.put(num, map.get(num) - 1);
                if (map.get(num) == 0) {
                    map.remove(num);
                }
            }
        }

        return Arrays.copyOfRange(res, 0, index);
    }

    /**
     * 排序双指针
     * 时间复杂度 O(logm + logn)  这里主要是排序的时间
     * 空间复杂度 O(min(m,n))  这里返回值也是需要一个数组
     */
    public int[] solution2(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int len1 = nums1.length;
        int len2 = nums2.length;

        int[] res = new int[Math.min(len1, len2)];

        int idx = 0;
        int idx1 = 0;
        int idx2 = 0;

        while (idx1 < len1 && idx2 < len2) {
            int num1 = nums1[idx1];
            int num2 = nums2[idx2];

            if (num1 == num2) {
                res[idx++] = num1;
                idx1++;
                idx2++;
            } else if (num1 < num2) {
                idx1++;
            } else {
                idx2++;
            }
        }

        return Arrays.copyOfRange(res, 0, idx);
    }

    public int[] solution0(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums1);

        int m = nums1.length;
        int n = nums2.length;

        int minLen = Math.min(m, n);
        int[] ans = new int[minLen];

        int i = 0;
        int j = 0;
        int tail = 0;
        while (i < m && j < n) {
            if (nums1[i] == nums2[j]) {
                ans[tail++] = nums1[i];
                i++;
                j++;
            } else if (nums1[i] < nums2[j]) {
                i++;
            } else {
                j++;
            }
        }
        return Arrays.copyOfRange(ans, 0, tail);
    }

}
//leetcode submit region end(Prohibit modification and deletion)
