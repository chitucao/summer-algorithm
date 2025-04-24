//给定一个可包含重复数字的序列 nums ，按任意顺序 返回所有不重复的全排列。
//
//
//
// 示例 1：
//
//
//输入：nums = [1,1,2]
//输出：
//[[1,1,2],
// [1,2,1],
// [2,1,1]]
//
//
// 示例 2：
//
//
//输入：nums = [1,2,3]
//输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 8
// -10 <= nums[i] <= 10
//
// Related Topics 数组 回溯 👍 978 👎 0


import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：排序回溯
 * 解法2：下一个排列
 */
class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        return solution1(nums);
    }

    /**
     * 排序回溯
     * 时间复杂度 O(n * n!)
     * 空间复杂度 O(n)
     * <p>
     * #思路
     * 在排列之前先将数组排序，保证相同的元素在同一个位置；
     * 使用一个visited来记录访问过的位置，避免再次访问；
     * 同时根据 i> 0 && num[i] == num[i-1] && !visited(i-1) 表示有跳过中间的元素，这时需要跳过，在下次循环中先加入i-1的再加入i；
     * 回溯的终止条件是perm排列的元素数量；
     */
    boolean[] visited;
    List<List<Integer>> res = new ArrayList<>();
    LinkedList<Integer> path = new LinkedList<>();


    public List<List<Integer>> solution1(int[] nums) {
        if (nums == null || nums.length == 0) {
            return res;
        }
        int n = nums.length;
        visited = new boolean[n];   // 记录已经访问过的位置
        Arrays.sort(nums);  // 注意要提前排序

        backtrack(nums);

        return res;

    }

    private void backtrack(int[] nums) {
        int n = nums.length;
        if (path.size() == n) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < n; i++) {
            // 1.path中已经用过的位置不能再用
            // 2.相同元素只能有一个组合，这里保证严格从左到右
            if (visited[i] || (i > 0 && nums[i] == nums[i - 1] && !visited[i - 1])) {
                continue;
            }
            visited[i] = true;
            path.add(nums[i]);
            backtrack(nums);
            visited[i] = false;
            path.removeLast();  // 注意复位
        }
    }

    /**
     * 下一个排列
     * 参考剑指Offer 38 字符串的排列
     * 参考32 下一个排列 用于取唯一值
     */
    public List<List<Integer>> solution2(int[] nums) {
        Arrays.sort(nums);  // 注意要提前排序
        do {
            path = new LinkedList<>();
            for (int num : nums) {
                path.add(num);
            }
            res.add(path);
        } while (nextPerm(nums));
        return res;
    }

    private boolean nextPerm(int[] nums) {
        int n = nums.length;

        // 1、找到相邻逆序对，i最后达到逆序对的前面一位
        int i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        // 如果全部是逆序，就是最大的数，直接退出
        if (i < 0) {
            return false;   // do while第一次排序的时候已经添加了
        }

        // 2、从逆序对中找到第一个比nums[i]大的元素，交换位置
        int j = n - 1;
        while (j >= 0 && nums[i] >= nums[j]) {
            j--;
        }
        swap(nums, i, j);

        // 3、反转后面的逆序对
        reverse(nums, i + 1);
        return true;
    }


    private void reverse(int[] nums, int begin) {
        int l = begin;
        int r = nums.length - 1;
        while (l < r) {
            swap(nums, l, r);
            l++;
            r--;
        }
    }

    private void swap(int[] nums, int p, int q) {
        int temp = nums[p];
        nums[p] = nums[q];
        nums[q] = temp;
    }


    public List<List<Integer>> solution0(int[] nums) {
        if (nums == null || nums.length == 0) {
            return res;
        }
        backtrack0(nums);
        return res;
    }

    private void backtrack0(int[] nums) {
        int n = nums.length;
        if (path.size() == n) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < n; i++) {
            if (visited[i] || (i > 0 && nums[i] == nums[i - 1] && !visited[i - 1])) {
                continue;
            }

            path.add(nums[i]);
            visited[i] = true;

            backtrack0(nums);

            path.pollLast();
            visited[i] = false;
        }
    }

}
//leetcode submit region end(Prohibit modification and deletion)
