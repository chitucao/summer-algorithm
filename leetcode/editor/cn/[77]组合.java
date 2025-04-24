//给定两个整数 n 和 k，返回范围 [1, n] 中所有可能的 k 个数的组合。 
//
// 你可以按 任何顺序 返回答案。 
//
// 
//
// 示例 1： 
//
// 
//输入：n = 4, k = 2
//输出：
//[
//  [2,4],
//  [3,4],
//  [2,3],
//  [1,2],
//  [1,3],
//  [1,4],
//] 
//
// 示例 2： 
//
// 
//输入：n = 1, k = 1
//输出：[[1]] 
//
// 
//
// 提示： 
//
// 
// 1 <= n <= 20 
// 1 <= k <= n 
// 
//
// Related Topics 回溯 👍 1184 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;

/**
 * 解法1：回溯
 */
class Solution {
    public List<List<Integer>> combine(int n, int k) {
        return solution0(n, k);
    }

    List<List<Integer>> res = new ArrayList<>();
    List<Integer> path = new ArrayList<>();

    public List<List<Integer>> solution0(int n, int k) {
        dfs(n, k, 1);
        return res;
    }

    private void dfs(int n, int k, int idx) {
        // 剪枝操作  目前的元素加上剩下的所有元素小于k，可以直接返回了
        if (path.size() + (n - idx + 1) < k) {
            return;
        }
        if (path.size() == k) {
            res.add(new ArrayList<>(path));
            return;
        }

        // 选择当前元素
        path.add(idx);
        dfs(n, k, idx + 1);

        // 不选择当前元素
        path.remove(path.size() - 1);
        dfs(n, k, idx + 1);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
