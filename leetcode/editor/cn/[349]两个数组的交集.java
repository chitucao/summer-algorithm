//给定两个数组，编写一个函数来计算它们的交集。
//
//
//
// 示例 1：
//
// 输入：nums1 = [1,2,2,1], nums2 = [2,2]
//输出：[2]
//
//
// 示例 2：
//
// 输入：nums1 = [4,9,5], nums2 = [9,4,9,8,4]
//输出：[9,4]
//
//
//
// 说明：
//
//
// 输出结果中的每个元素一定是唯一的。
// 我们可以不考虑输出结果的顺序。
//
// Related Topics 数组 哈希表 双指针 二分查找 排序 👍 416 👎 0

import top.dennyfly.datastructure.bobo.L12_AVL_Tree.AVLTree;

import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：两个哈希集合
 * 解法2：排序双指针
 */
class Solution {

    public int[] intersection(int[] nums1, int[] nums2) {
        return solution2(nums1, nums2);
    }

    /**
     * 两个哈希集合
     * 时间复杂度 O(m+n) 遍历加入集合的时间和判断是否包含的时间
     * 空间复杂度 O(m+n)
     * #思路
     * 1.首先将两个数组的元素加入集合1和集合2；
     * 2.然后遍历数据量较小的集合（减少遍历的次数），判断两外一个集合中是否包含；
     */
    public int[] solution1(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }
        for (int num : nums2) {
            set2.add(num);
        }

        List<Integer> list = new ArrayList<>();
        buildRes(set1, set2, list);

        int[] res = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i);
        }
        return res;
    }

    private void buildRes(HashSet<Integer> set1, HashSet<Integer> set2, List<Integer> list) {
        if (set2.size() < set1.size()) {
            buildRes(set2, set1, list);
            return;
        }

        for (Integer num : set1) {
            if (set2.contains(num)) {
                list.add(num);
            }
        }
    }

    /**
     * 排序双指针
     * 时间复杂度 O(logm + logn)
     * 空间复杂度 O(min(m,n))    这里需要一个临时数组记录
     */
    public int[] solution2(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int m = nums1.length;
        int n = nums2.length;

        int minLen = Math.min(m, n);
        int[] ans = new int[minLen];

        int i = 0;
        int j = 0;
        int tail = 0;

        while (i < m && j < n) {
            if (nums1[i] == nums2[j]) {
                if (tail == 0 || nums1[i] != ans[tail - 1]) {
                    ans[tail++] = nums1[i];
                }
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
