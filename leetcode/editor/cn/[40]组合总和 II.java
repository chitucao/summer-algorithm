//给定一个候选人编号的集合 candidates 和一个目标数 target ，找出 candidates 中所有可以使数字和为 target 的组合。
//
// candidates 中的每个数字在每个组合中只能使用 一次 。
//
// 注意：解集不能包含重复的组合。
//
//
//
// 示例 1:
//
//
//输入: candidates = [10,1,2,7,6,1,5], target = 8,
//输出:
//[
//[1,1,6],
//[1,2,5],
//[1,7],
//[2,6]
//]
//
// 示例 2:
//
//
//输入: candidates = [2,5,2,1,2], target = 5,
//输出:
//[
//[1,2,2],
//[5]
//]
//
//
//
// 提示:
//
//
// 1 <= candidates.length <= 100
// 1 <= candidates[i] <= 50
// 1 <= target <= 30
//
//
// Related Topics 数组 回溯 👍 1156 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.*;

/**
 * 解法1：回溯
 */
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        return solution1(candidates, target);
    }

    List<List<Integer>> res = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    List<int[]> freq = new ArrayList<>();

    /**
     * 回溯
     * 时间复杂度 O(n * 2^n)
     * 空间复杂度 O(n)
     */
    public List<List<Integer>> solution1(int[] candidates, int target) {
        if (candidates == null || candidates.length == 0) {
            return res;
        }

        // 排序
        Arrays.sort(candidates);

        // 组装freq
        for (int num : candidates) {
            if (freq.isEmpty() || freq.get(freq.size() - 1)[0] != num) {
                freq.add(new int[]{num, 1});
            } else {
                ++freq.get(freq.size() - 1)[1];
            }
        }

        backtrack(0, target);

        return res;
    }

    private void backtrack(int idx, int target) {
        // 结束
        if (target == 0) {
            res.add(new ArrayList<>(path));
            return;
        }

        // 访问了所有元素或者剩下的元素大于target
        if (idx == freq.size() || freq.get(idx)[0] > target) {
            return;
        }

        // 不选择当前元素
        backtrack(idx + 1, target);

        // 选择当前元素，这里决定选择多少次
        int most = Math.min(target / freq.get(idx)[0], freq.get(idx)[1]);
        for (int i = 1; i <= most; i++) {
            path.add(freq.get(idx)[0]);
            backtrack(idx + 1, target - i * freq.get(idx)[0]);
        }

        // 撤回操作
        for (int i = 1; i <= most; i++) {
            path.remove(path.size() - 1);
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
