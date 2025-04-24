//输入一个字符串，打印出该字符串中字符的所有排列。
//
//
//
// 你可以以任意顺序返回这个字符串数组，但里面不能有重复元素。
//
//
//
// 示例:
//
// 输入：s = "abc"
//输出：["abc","acb","bac","bca","cab","cba"]
//
//
//
//
// 限制：
//
// 1 <= s 的长度 <= 8
// Related Topics 字符串 回溯 👍 500 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * 解法1：排序+回溯
 * 解法2：下一个排列
 */
class Solution {
    public String[] permutation(String s) {
        return solution0(s);
    }

    /**
     * 排序+回溯
     * 时间复杂度 O(n * n!)
     * 空间复杂度 O(n)
     * #思路
     * 使用一个visited数组记录已经使用过的索引；
     * 重复字符时，一定保证是按照顺序从左到右放入，否则跳过不按照顺序放入的；
     * <p>
     * 这里不用i也可以，直接根据perm的长度来判断
     */
    boolean[] visted;

    public String[] solution1(String s) {
        int n = s.length();
        visted = new boolean[n];

        List<String> res = new ArrayList<>();

        // 排序，保证相同元素在同一个位置
        char[] arr = s.toCharArray();
        Arrays.sort(arr);

        StringBuffer perm = new StringBuffer();
        backtrack(arr, perm, res);

        // 组装返回结果
        return res.toArray(new String[res.size()]);
    }

    private void backtrack(char[] arr, StringBuffer perm, List<String> res) {
        int n = arr.length;
        // 这里其实不用这个指针也行，根绝perm的size来判断
        if (perm.length() == n) {
            res.add(perm.toString());
            return;
        }
        // 从排序后的数组任意一个位置开始
        for (int j = 0; j < n; j++) {
            // 处理重复元素，保证相同的字符一定都是取的最左边的那个
            if (visted[j] || (j > 0 && !visted[j - 1] && arr[j - 1] == arr[j])) {
                continue;
            }
            visted[j] = true;
            perm.append(arr[j]);

            backtrack(arr, perm, res);

            // 复位
            perm.deleteCharAt(perm.length() - 1);
            visted[j] = false;
        }
    }

    /**
     * 下一个排列
     * 时间复杂度 O(n * n!)
     * 空间复杂度 O(1)
     * #思路
     * 按照字典序升序排列，每次找到下一个排列，这里是根据char数组的大小进行排列
     */
    public String[] solution2(String s) {
        List<String> res = new ArrayList<>();
        int n = s.length();
        char[] arr = s.toCharArray();

        Arrays.sort(arr);  // 注意排序
        do {
            res.add(new String(arr));   // 至少执行一次初始（避免一开始就是升序的情况）
        } while (nextPerm(arr));

        return res.toArray(new String[res.size()]);
    }

    private boolean nextPerm(char[] arr) {
        // 从右向左找到相邻升序的第一个元素
        int i = arr.length - 2;
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        // 这里表示表示全部是降序，全排列结束了，注意这里边界值是小于0
        if (i < 0) {
            return false;
        }

        // 找到右边第一个较小元素
        int j = arr.length - 1;
        while (j >= 0 && arr[i] >= arr[j]) {
            j--;
        }
        swap(arr, i, j);
        reverse(arr, i + 1);

        // 继续进行下一次排列
        return true;
    }

    private void reverse(char[] arr, int start) {
        int left = start;
        int right = arr.length - 1;
        while (left < right) {
            swap(arr, left, right);
            left++;
            right--;
        }
    }

    private void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public String[] solution0(String s) {
        List<String> res = new ArrayList<>();
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        do {
            res.add(new String(arr));
        } while (nextPerm0(arr));
        return res.toArray(new String[res.size()]);
    }

    private boolean nextPerm0(char[] nums) {
        int n = nums.length;
        int i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        if (i < 0) {
            return false;
        }
        int j = n - 1;
        while (j >= 0 && nums[i] >= nums[j]) {
            j--;
        }
        swap(nums, i, j);
        reverse(nums, i + 1);
        return true;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
