//输入一个非负整数数组，把数组里所有数字拼接起来排成一个数，打印能拼接出的所有数字中最小的一个。
//
//
//
// 示例 1:
//
// 输入: [10,2]
//输出: "102"
//
// 示例 2:
//
// 输入: [3,30,34,5,9]
//输出: "3033459"
//
//
//
// 提示:
//
//
// 0 < nums.length <= 100
//
//
// 说明:
//
//
// 输出结果可能非常大，所以你需要返回一个字符串而不是整数
// 拼接起来的数字可能会有前导 0，最后结果不需要去掉前导 0
//
// Related Topics 贪心 字符串 排序 👍 386 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.Comparator;
import java.util.Queue;

/**
 * 解法1：快排排序
 * 解法2：内置函数
 */
class Solution {
    public String minNumber(int[] nums) {
        return solution2(nums);
    }

    /**
     * 快速排序
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(n)
     * #思路
     * 1.自定义字符串比较方法，将i和j分别和l相加左比较，保证l位置的元素到达正确位置；
     * 2.交换i和j的位置；
     * 3.最后将i位置的元素和l交换，返回i分区；
     */
    public String solution1(int[] nums) {
        String[] strs = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            strs[i] = String.valueOf(nums[i]);
        }
        quickSort(strs, 0, strs.length - 1);

        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str);
        }
        return sb.toString(); 
    }

    private void quickSort(String[] strs, int l, int r) {
        if (l >= r) {
            return;
        }
        int pivot = partition(strs, l, r);
        quickSort(strs, l, pivot - 1);
        quickSort(strs, pivot + 1, r);
    }

    private int partition(String[] strs, int l, int r) {
        int i = l;
        int j = r;
        String pivot = strs[i];
        while (i < j) {
            // 注意这里是以l为比较条件，最终l位置的元素到达正确的位置
            while (i < j && (strs[j] + strs[l]).compareTo(strs[l] + strs[j]) >= 0) {
                j--;
            }
            while (i < j && (strs[i] + strs[l]).compareTo(strs[l] + strs[i]) <= 0) {
                i++;
            }
            // 交换i和j的位置
            pivot = strs[i];
            strs[i] = strs[j];
            strs[j] = pivot;
        }
        strs[i] = strs[l];
        strs[l] = pivot;
        return i;
    }

    /**
     * 内置函数
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(n)
     */
    public String solution2(int[] nums) {
        String[] strs = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            strs[i] = String.valueOf(nums[i]);
        }
        Arrays.sort(strs, (x, y) -> (x + y).compareTo(y + x));

        StringBuilder res = new StringBuilder();
        for (String str : strs) {
            res.append(str);
        }
        return res.toString();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
