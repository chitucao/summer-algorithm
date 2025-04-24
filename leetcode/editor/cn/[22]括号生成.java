//数字 n 代表生成括号的对数，请你设计一个函数，用于能够生成所有可能的并且 有效的 括号组合。
//
//
//
// 示例 1：
//
//
//输入：n = 3
//输出：["((()))","(()())","(())()","()(())","()()()"]
//
//
// 示例 2：
//
//
//输入：n = 1
//输出：["()"]
//
//
//
//
// 提示：
//
//
// 1 <= n <= 8
//
// Related Topics 字符串 动态规划 回溯 👍 2349 👎 0


import java.util.ArrayList;
import java.util.List;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：暴力递归
 * 解法2：回溯 PF
 * 解法3：动态规划+记忆
 */
class Solution {
    public List<String> generateParenthesis(int n) {
        return solution0(n);
    }

    /**
     * 暴力递归
     * 时间复杂度 O(2^2n * n)    2^2n个位置，遍历n次（其实是2n次）
     * 空间复杂度 O(n)
     * #思路
     * 暴力填充每个位置，得到所有的组合，最后校验最终结果是否正确；
     * 这里是不是可以理解为一种简单的回溯？但是只有向前，没有向后，每一步两种选择，递归果然是一棵树；
     * 递归到达叶子节点，自然就会返回，进入另一个递归选择；
     */
    public List<String> solution1(int n) {
        List<String> res = new ArrayList<>();
        char[] charArr = new char[2 * n];
        forceRecur(charArr, res, 0);
        return res;
    }

    private void forceRecur(char[] charArr, List<String> res, int idx) {
        int n = charArr.length;
        if (idx == n) {
            if (isValid(charArr)) {
                res.add(new String(charArr));
            }
            return;
        }
        charArr[idx] = '(';
        forceRecur(charArr, res, idx + 1);
        charArr[idx] = ')';
        forceRecur(charArr, res, idx + 1);
    }

    private boolean isValid(char[] charArr) {
        int braCount = 0;
        for (char ch : charArr) {
            if (ch == '(') {
                braCount++;
            }
            if (ch == ')') {
                braCount--;
            }
            if (braCount < 0) {     // 注意这里的判断，如果首先出现 ')' 是不允许的
                return false;
            }
        }
        return braCount == 0;
    }

    /**
     * 回溯
     * 时间复杂度 O(4^n / n * √￣n)
     * 空间复杂度 O(n)
     * #思路
     * 基于方法1的优化
     * 注意这里回溯的是放入左边位置还是放入右边位置，也就是open和close两个变量;
     * 1.只有左边括号小于一半时，才继续放入左边括号；
     * 2.右边括号必须小于左边括号的数量，才能放入右边括号；
     * 这里根据上面两个规则其实已经校验了括号的有效性，所以不需要再次校验括号；
     */
    public List<String> solution2(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        backtrack(n, res, sb, 0, 0);
        return res;
    }

    private void backtrack(int n, List<String> res, StringBuilder sb, int open, int close) {
        if (sb.length() == n * 2) {  // 注意一对的长度是2 * n
            res.add(sb.toString());
            return;
        }
        if (open < n) {
            sb.append("(");
            backtrack(n, res, sb, open + 1, close); // 注意回溯的变量是open和close
            sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(")");
            backtrack(n, res, sb, open, close + 1);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    /**
     * 动态规划+记忆
     * 时间复杂度 O(4^n / n * √￣n)
     * 空间复杂度 O(4^n / n * √￣n)
     * <p>
     * #思路
     * (a)b  a长度标记为i，枚举左括号对应的右括号，那么a表示长度dprecur(i)，b表示长度dprecur(n-i-1)；
     * 使用一个cache数组记录n的所有可能;
     * 遍历n的长度，记录下所有的可能；
     * <p>
     * a的所有位置i，其实是i * 2 +1，b的所有位置是n-i-1
     * 例如i = 0，n= 4，a =1，b =3
     * i = 1，a = 3，
     */
    ArrayList[] cache = new ArrayList[100];

    public List<String> solution3(int n) {
        if (cache[n] != null) {
            return cache[n];
        }

        ArrayList<String> res = new ArrayList<>();
        // 递归结束，n长度为0
        if (n == 0) {
            res.add("");
        } else {
            for (int i = 0; i < n; i++) {
                // a的所有可能性
                for (String left : solution3(i)) {
                    // b的所有可能性
                    for (String right : solution3(n - i - 1)) {
                        res.add("(" + left + ")" + right);
                    }
                }
            }
        }
        cache[n] = res;
        return res;
    }


    public List<String> solution0(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder path = new StringBuilder();
        backtrack0(res, path, n, 0, 0);
        return res;
    }

    private void backtrack0(List<String> res, StringBuilder sb, int n, int open, int close) {
        if (sb.length() == 2 * n) {
            res.add(sb.toString());
            return;
        }
        if (open < n) {
            sb.append("(");
            backtrack0(res, sb, n, open + 1, close);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(")");
            backtrack0(res, sb, n, open, close + 1);
            sb.deleteCharAt(sb.length() - 1);
        }
    }


}
//leetcode submit region end(Prohibit modification and deletion)
