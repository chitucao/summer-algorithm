//给你一个整数数组 nums ，其中可能包含重复元素，请你返回该数组所有可能的子集（幂集）。 
//
// 解集 不能 包含重复的子集。返回的解集中，子集可以按 任意顺序 排列。 
//
// 
// 
// 
// 
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,2,2]
//输出：[[],[1],[1,2],[1,2,2],[2],[2,2]]
// 
//
// 示例 2： 
//
// 
//输入：nums = [0]
//输出：[[],[0]]
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10 
// -10 <= nums[i] <= 10 
// 
//
// Related Topics 位运算 数组 回溯 👍 972 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 解法1：排序全排列
 * 解法2：回溯
 */
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        return solution2(nums);
    }

    /**
     * 排序全排列
     * 时间复杂度 O(n * 2^n)
     * 空间复杂度 O(n)
     */
    public List<List<Integer>> solution1(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums == null) {
            return res;
        }
        Arrays.sort(nums);
        int n = nums.length;
        List<Integer> path = null;

        for (int i = 0; i < (1 << n); i++) {
            boolean flag = true;
            path = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                if (((1 << j) & i) != 0) {
                    // 这里判断上一个元素是否相同并且满足条件  i>>(j-1) & 1 表示上一位
                    if (j > 0 && ((i >> (j - 1)) & 1) == 0 && nums[j] == nums[j - 1]) {
                        flag = false;
                        break;
                    }
                    path.add(nums[j]);
                }
            }
            if (flag) {
                res.add(path);
            }
        }
        return res;
    }

    List<List<Integer>> res2 = new ArrayList<>();
    List<Integer> path2 = new ArrayList<>();

    public List<List<Integer>> solution2(int[] nums) {
        if (nums == null) {
            return res2;
        }
        Arrays.sort(nums);

        dfs(false, nums, 0);
        return res2;
    }

    private void dfs(boolean choosePre, int[] nums, int idx) {
        int n = nums.length;
        if (idx == n) {
            res2.add(new ArrayList<>(path2));
            return;
        }

        // 不选择当前节点
        dfs(false, nums, idx + 1);
        if (!choosePre && idx > 0 && nums[idx] == nums[idx - 1]) {
            return;
        }

        // 选择当前节点
        path2.add(nums[idx]);
        dfs(true, nums, idx + 1);

        path2.remove(path2.size() - 1);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
