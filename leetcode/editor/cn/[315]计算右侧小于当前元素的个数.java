//给你一个整数数组 nums ，按要求返回一个新数组 counts 。数组 counts 有该性质： counts[i] 的值是 nums[i] 右侧小于 
//nums[i] 的元素的数量。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [5,2,6,1]
//输出：[2,1,1,0] 
//解释：
//5 的右侧有 2 个更小的元素 (2 和 1)
//2 的右侧仅有 1 个更小的元素 (1)
//6 的右侧有 1 个更小的元素 (1)
//1 的右侧有 0 个更小的元素
// 
//
// 示例 2： 
//
// 
//输入：nums = [-1]
//输出：[0]
// 
//
// 示例 3： 
//
// 
//输入：nums = [-1,-1]
//输出：[0,0]
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁵ 
// -10⁴ <= nums[i] <= 10⁴ 
// 
// Related Topics 树状数组 线段树 数组 二分查找 分治 有序集合 归并排序 👍 680 👎 0

import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public List<Integer> countSmaller(int[] nums) {
        return solution1(nums);
    }

    public List<Integer> solution1(int[] nums) {
        // 结果接收
        int[] res = new int[nums.length];

        // index表示排序好的索引下标
        int[] index = new int[res.length];
        for (int i = 0; i < nums.length; i++) {
            index[i] = i;
        }

        mergeSorting(nums, index, 0, nums.length - 1, res);

        // 处理返回结果
        List<Integer> list = new LinkedList<>();
        for (int re : res) {
            list.add(re);
        }
        return list;
    }

    private void mergeSorting(int[] nums, int[] index, int p, int r, int[] res) {
        if (p >= r) {
            return;
        }
        int q = p + (r - p) / 2;
        mergeSorting(nums, index, p, q, res);
        mergeSorting(nums, index, q + 1, r, res);
        merge2(nums, index, p, q, r, res);
    }

    // 合并数组方式2，右边每找到一个逆值，左边后面元素遍历+1
    private void merge1(int[] nums, int[] index, int p, int q, int r, int[] res) {
        int i = p;
        int j = q + 1;

        // 临时数组，存放排序好的下标
        int[] tmp = new int[r - p + 1];
        int k = 0;

        while (i <= q && j <= r) {
            if (nums[index[i]] > nums[index[j]]) {
                // 说明从i到q的元素都比右边的元素大，遍历+1，注意这里会导致n^2的复杂度
                for (int t = i; t <= q; t++) {
                    res[index[t]]++;
                }
                tmp[k++] = index[j++];
            } else {
                tmp[k++] = index[i++];
            }
        }

        while (i <= q) {
            tmp[k++] = index[i++];
        }
        while (j <= r) {
            tmp[k++] = index[j++];
        }

        for (int f = 0; f <= r - p; f++) {
            index[p + f] = tmp[f];
        }
    }

    // 合并数组方式2，每个下标的逆序值用一个count变量记录
    private void merge2(int[] nums, int[] index, int p, int q, int r, int[] res) {
        int i = p;
        int j = q + 1;

        // 临时数组，存放排序好的下标
        int[] tmp = new int[r - p + 1];
        int k = 0;

        // 引入一个变量记录，记录右边小于该值的元素计数
        int count = 0;

        while (i <= q && j <= r) {
            if (nums[index[i]] > nums[index[j]]) {
                count++;
                tmp[k++] = index[j++];
            } else {
                res[index[i]] += count;
                tmp[k++] = index[i++];
            }
        }

        while (i <= q) {
            // 左边的处理的时候都需要加上count
            res[index[i]] += count;
            tmp[k++] = index[i++];
        }

        while (j <= r) {
            tmp[k++] = index[j++];
        }

        for (int f = 0; f <= r - p; f++) {
            index[p + f] = tmp[f];
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
