//给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，找出 candidates 中可以使数字和为目标数 target 的
// 所有 不同组合 ，并以列表形式返回。你可以按 任意顺序 返回这些组合。 
//
// candidates 中的 同一个 数字可以 无限制重复被选取 。如果至少一个数字的被选数量不同，则两种组合是不同的。 
//
// 对于给定的输入，保证和为 target 的不同组合数少于 150 个。 
//
// 
//
// 示例 1： 
//
// 
//输入：candidates = [2,3,6,7], target = 7
//输出：[[2,2,3],[7]]
//解释：
//2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
//7 也是一个候选， 7 = 7 。
//仅有这两种组合。 
//
// 示例 2： 
//
// 
//输入: candidates = [2,3,5], target = 8
//输出: [[2,2,2,2],[2,3,3],[3,5]] 
//
// 示例 3： 
//
// 
//输入: candidates = [2], target = 1
//输出: []
// 
//
// 
//
// 提示： 
//
// 
// 1 <= candidates.length <= 30 
// 1 <= candidates[i] <= 200 
// candidate 中的每个元素都 互不相同 
// 1 <= target <= 500 
// 
// Related Topics 数组 回溯 👍 1749 👎 0


import java.util.ArrayList;
import java.util.List;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：回溯
 */
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        return solution0(candidates, target);
    }

    /**
     * 回溯
     * 时间复杂度 O(S) S为所有可行解的长度之和
     * 空间复杂度 O(target) 空间复杂度主要取决于递归的栈深度，最差的情况下需要递归O(target)层
     */
    public List<List<Integer>> solution1(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        List<Integer> path = new ArrayList<>();
        dfs(candidates, target, res, path, 0);
        return res;
    }

    // 这里的idx用于判断是否超过数组的边界
    // 这里回溯的是位置idx，终止条件是target == 0
    public void dfs(int[] candidates, int target, List<List<Integer>> res, List<Integer> path, int idx) {
        // 终止条件1：选择完所有的组合
        if (idx == candidates.length) {
            return;
        }
        // 终止条件2：target为0了
        if (target == 0) {
            res.add(new ArrayList<Integer>(path));
            return;
        }
        // 状态1：跳过当前数
        dfs(candidates, target, res, path, idx + 1);
        // 状态2：选择当前数
        if (target - candidates[idx] >= 0) {
            path.add(candidates[idx]);
            // 注意两点，一是target需要减去，二是可以重复选择，所以这里还是idx
            dfs(candidates, target - candidates[idx], res, path, idx);
            // 回溯的撤销操作
            path.remove(path.size() - 1);
        }
    }

    public List<List<Integer>> solution0(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        backtrack(candidates, target, 0, res, path);
        return res;
    }

    private void backtrack(int[] candidates, int target, int idx, List<List<Integer>> res, List<Integer> path) {
        if (idx == candidates.length) {
            return;
        }
        if (target == 0) {
            res.add(new ArrayList<>(path));
            return;
        }

        backtrack(candidates, target, idx + 1, res, path);

        if (target >= candidates[idx]) {
            path.add(candidates[idx]);
            backtrack(candidates, target - candidates[idx], idx, res, path);
            path.remove(path.size() - 1);
        }
    }

}
//leetcode submit region end(Prohibit modification and deletion)
