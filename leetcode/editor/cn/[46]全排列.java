//给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。
//
//
//
// 示例 1：
//
//
//输入：nums = [1,2,3]
//输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
//
//
// 示例 2：
//
//
//输入：nums = [0,1]
//输出：[[0,1],[1,0]]
//
//
// 示例 3：
//
//
//输入：nums = [1]
//输出：[[1]]
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 6
// -10 <= nums[i] <= 10
// nums 中的所有整数 互不相同
//
// Related Topics 数组 回溯 👍 1757 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * 解法1：回溯 交换
 * 解法2：回溯 暴力
 */
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        return solution1(nums);
    }

    List<List<Integer>> res = new ArrayList<>();
    LinkedList<Integer> path = new LinkedList<>();

    /**
     * 回溯 交换
     * 时间复杂度 O(n * n!)
     * 空间复杂度 O(n)
     * <p>
     * #思路
     * idx表示放入第idx个位置的元素，可能放入i位置的元素，也可能不放入，所以有撤销操作；
     * idx的位置放入后，将其位置和实际元素i交换，这样后面就不会再次访问到i对应的元素了
     */
    public List<List<Integer>> solution1(int[] nums) {
        for (int num : nums) {
            path.add(num);
        }
        backtrack(0);
        return res;
    }

    // 这里的nums也可以不传过来，n可以根据path获取
    private void backtrack(int idx) {
        int n = path.size();
        // 填完所有的位置了
        if (idx == n) {
            res.add(new ArrayList<>(path));
            return;
        }

        // idx位置可能放入任意i位置的元素，所以是一个循环，注意这里i是从idx位置开始，之前的已经放过了
        for (int i = idx; i < n; i++) {
            Collections.swap(path, idx, i);
            // 递归在下一个位置放入元素
            backtrack(idx + 1);
            // 也有可能不在当前i位置放入元素
            Collections.swap(path, idx, i);
        }
    }

    /**
     * 回溯 暴力
     * 时间复杂度 O(n * n!)
     * 空间复杂度 O(n)
     * #思路
     * 这里面每次回溯都会访问所有元素，性能会差一点
     */

    public List<List<Integer>> solution2(int[] nums) {
        backtrack(nums);
        return res;
    }

    private void backtrack(int[] nums) {
        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path)); // 注意因为是引用类型，所以每次需要new后加入
            return;
        }

        // 这里是从0到n，通过contains判断
        for (int i = 0; i < nums.length; i++) {
            if (path.contains(nums[i])) {
                continue;
            }
            path.add(nums[i]);
            backtrack(nums);
            path.removeLast();
        }
    }

    public List<List<Integer>> solution0(int[] nums) {
        for (int num : nums) {
            path.add(num);
        }
        backtrack0(0);
        return res;
    }

    private void backtrack0(int idx) {
        if (idx == path.size()) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = idx; i < path.size(); i++) {
            Collections.swap(path, idx, i);
            backtrack0(idx + 1);
            Collections.swap(path, idx, i);
        }
    }


}
//leetcode submit region end(Prohibit modification and deletion)
