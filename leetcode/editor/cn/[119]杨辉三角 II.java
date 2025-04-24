//给定一个非负索引 rowIndex，返回「杨辉三角」的第 rowIndex 行。
//
// 在「杨辉三角」中，每个数是它左上方和右上方的数的和。
//
//
//
//
//
// 示例 1:
//
//
//输入: rowIndex = 3
//输出: [1,3,3,1]
//
//
// 示例 2:
//
//
//输入: rowIndex = 0
//输出: [1]
//
//
// 示例 3:
//
//
//输入: rowIndex = 1
//输出: [1,1]
//
//
//
//
// 提示:
//
//
// 0 <= rowIndex <= 33
//
//
//
//
// 进阶：
//
// 你可以优化你的算法到 O(rowIndex) 空间复杂度吗？
//
// Related Topics 数组 动态规划 👍 445 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;

/**
 * 解法1：递推
 * 解法2：单行优化
 * 解法3：单行倒序添加
 * 解法4：线性递推
 */
class Solution {
    public List<Integer> getRow(int rowIndex) {
        return solution4(rowIndex);
    }

    /**
     * 递推
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n^2)
     */
    public List<Integer> solution1(int rowIndex) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> level = null;
        for (int i = 0; i <= rowIndex; i++) {
            level = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    level.add(1);
                } else {
                    level.add(res.get(i - 1).get(j - 1) + res.get(i - 1).get(j));
                }
            }
            res.add(level);
        }
        return res.get(rowIndex);
    }

    /**
     * 单行优化
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n)
     */
    public List<Integer> solution2(int rowIndex) {
        List<Integer> pre = null;
        List<Integer> cur = null;
        for (int i = 0; i <= rowIndex; i++) {
            cur = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    cur.add(1);
                } else {
                    cur.add(pre.get(j - 1) + pre.get(j));
                }
            }
            pre = cur;
        }
        return pre;
    }

    /**
     * 单行倒序添加
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(1)
     */
    public List<Integer> solution3(int rowIndex) {
        List<Integer> level = new ArrayList<>();
        level.add(1);
        for (int i = 1; i <= rowIndex; i++) {
            level.add(0);
            for (int j = i; j > 0; j--) {
                level.set(j, level.get(j) + level.get(j - 1));
            }
        }
        return level;
    }

    /**
     * 线性递推
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public List<Integer> solution4(int rowIndex) {
        List<Integer> level = new ArrayList<>();
        level.add(1);
        for (int i = 1; i <= rowIndex; i++) {
            level.add((int) ((long) level.get(i - 1) * (rowIndex - i + 1) / i));
        }
        return level;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
