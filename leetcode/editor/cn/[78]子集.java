//给你一个整数数组 nums ，数组中的元素 互不相同 。返回该数组所有可能的子集（幂集）。
//
// 解集 不能 包含重复的子集。你可以按 任意顺序 返回解集。
//
//
//
// 示例 1：
//
//
//输入：nums = [1,2,3]
//输出：[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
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
// nums 中的所有元素 互不相同
//
// Related Topics 位运算 数组 回溯 👍 1480 👎 0

import java.util.List;
import java.util.ArrayList;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：迭代与运算枚举子集
 * 解法2：递归dfs枚举子集
 */
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        return solution1(nums);
    }

    /**
     * 与运算
     * 时间复杂度 O(n x 2^n)     一共2^n个状态，每种状态需要O(n)的时间来构造子集
     * 空间复杂度 O(n)           需要一个临时数组记录子集
     * #思路
     * 1.与运算，外面构造最大111的数，里面1左移相应的位置判断值是否>0；
     */
    public List<List<Integer>> solution1(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        int n = nums.length;
        for (int mask = 0; mask < (1 << n); mask++) {   // 对应2^n状态
            path.clear();
            for (int i = 0; i < n; i++) {   // 每个状态n复杂度构建
                if ((mask & (1 << i)) != 0) {
                    path.add(nums[i]);
                }
            }
            res.add(new ArrayList<>(path));  // 注意new一下
        }
        return res;
    }


    /**
     * 递归（回溯？）深度优先搜索
     * 时间复杂度 O(n x 2^n)
     * 空间复杂度 O(n)
     * #思路
     * 1.递归判断选择当前元素和非当前元素
     */

    List<List<Integer>> res = new ArrayList<>();
    List<Integer> path = new ArrayList<>();

    public List<List<Integer>> solution2(int[] nums) {
        dfs(nums, 0);
        return res;
    }

    // 注意这里没有了循环，每个位置只有选和不选，不需要考虑所有位置
    private void dfs(int[] nums, int index) {
        if (index == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }


        // 选择当前元素
        path.add(nums[index]);
        dfs(nums, index + 1);
        // 不选择当前元素
        path.remove(path.size() - 1);
        dfs(nums, index + 1);
    }


    public List<List<Integer>> solution0(int[] nums) {
        if (nums == null || nums.length == 0) {
            return res;
        }
        int n = nums.length;
        for (int mask = 0; mask < (1 << n); mask++) {
            path = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    path.add(nums[i]);
                }
            }
            res.add(path);
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
