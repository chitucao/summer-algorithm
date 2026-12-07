//给定一个只包含三种字符的字符串：（ ，） 和 *，写一个函数来检验这个字符串是否为有效字符串。有效字符串具有如下规则： 
//
// 
// 任何左括号 ( 必须有相应的右括号 )。 
// 任何右括号 ) 必须有相应的左括号 ( 。 
// 左括号 ( 必须在对应的右括号之前 )。 
// * 可以被视为单个右括号 ) ，或单个左括号 ( ，或一个空字符串。 
// 一个空字符串也被视为有效字符串。 
// 
//
// 示例 1: 
//
// 
//输入: "()"
//输出: True
// 
//
// 示例 2: 
//
// 
//输入: "(*)"
//输出: True
// 
//
// 示例 3: 
//
// 
//输入: "(*))"
//输出: True
// 
//
// 注意: 
//
// 
// 字符串大小将在 [1，100] 范围内。 
// 
//
// Related Topics 栈 贪心 字符串 动态规划 👍 518 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：DP
 * 解法2：双栈
 * 解法3：贪心
 * @link 5,516,1312
 */
class Solution {
    public boolean checkValidString(String s) {
        return solution2(s);
    }

    /**
     * 区间动态规划
     * 时间复杂度 O(n^3)  O(n^2) 个区间，每个区间最多枚举 O(n) 个切点
     * 空间复杂度 O(n^2)
     *
     * # 状态定义
     *  dp[i][j]：子串 s[i..j]（两端都包含）能否变成有效的括号字符串
     *
     * # 思路
     * 非空的有效括号串只有两种结构（看第一个 ( 和谁配对）：
     *  1.包裹 (A)：第一个字符和最后一个字符配对，中间 A 有效
     *  2.拼接 AB：从中间某处切开，左右两段各自有效
     * * 的三种用法：当 ( 或 ) 在「包裹」里体现；当空字符串靠「拼接」+ dp[i][i] = true 体现
     *  例如 "*()"：切成 "*" 和 "()"，"*" 当空
     */
    public boolean solution1(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];

        // 长度为 1：只有 * 能有效（当空字符串），单独的 ( 或 ) 都无效
        for (int i = 0; i < n; i++) {
            dp[i][i] = s.charAt(i) == '*';
        }

        // 长度为 2：只能是 ()，即第一个能当 (、第二个能当 )，"**" 也满足
        // 单独处理是因为「包裹」要用中间部分 dp[i+1][j-1]，长度为 2 时中间是空串，这一格没有意义
        for (int i = 1; i < n; i++) {
            char a = s.charAt(i - 1);
            char b = s.charAt(i);
            dp[i - 1][i] = (a == '(' || a == '*') && (b == ')' || b == '*');
        }

        // 长度 >= 3
        // dp[i][j] 依赖：dp[i+1][j-1]、dp[k+1][j]（下面的行）和 dp[i][k]（同一行左边，k < j）
        // 所以 i 倒序保证下面的行已算完，j 正序保证同一行左边已算完
        for (int i = n - 3; i >= 0; i--) {
            char a = s.charAt(i);
            for (int j = i + 2; j < n; j++) {
                char b = s.charAt(j);
                // 包裹 (A)：s[i] 当 (，s[j] 当 )，中间 s[i+1..j-1] 也要有效
                if ((a == '(' || a == '*') && (b == ')' || b == '*')) {
                    dp[i][j] = dp[i + 1][j - 1];
                }
                // 拼接 AB：枚举切点 k，左边 s[i..k] 和右边 s[k+1..j] 都有效
                // k < j 保证右边不为空；!dp[i][j] 表示已经确认有效就不用再试别的切点
                for (int k = i; k < j && !dp[i][j]; k++) {
                    dp[i][j] = dp[i][k] && dp[k + 1][j];
                }
            }
        }
        return dp[0][n - 1];
    }

    /**
     * 双栈
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     *
     * # 思路
     * 两个栈分别记录 '(' 和 '*' 的下标（存下标是为了最后判断 * 在 ( 的前面还是后面）
     *  1.遇到 ')'：优先和 '(' 匹配，没有 '(' 再用 '*' 当 '(' 顶上，都没有则无效
     *    优先用 '(' 是因为它只能当左括号，'*' 更灵活，留着后面可能还要匹配剩下的 '('
     *  2.遍历完后：剩下的 '(' 只能靠它后面的 '*' 当 ')' 来匹配，多余的 '*' 当空字符串
     *
     * # 栈的选择
     *  用 Deque（ArrayDeque）当栈，push/pop 都操作队头；不用 java.util.Stack，它继承 Vector，方法都加了锁
     */
    public boolean solution2(String s) {
        int n = s.length();
        Deque<Integer> leftStack = new ArrayDeque<>(); // 未匹配的 '(' 的下标
        Deque<Integer> starStack = new ArrayDeque<>(); // 还没用掉的 '*' 的下标

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                leftStack.push(i);
            } else if (ch == '*') {
                starStack.push(i);
            } else {
                if (!leftStack.isEmpty()) {
                    leftStack.pop(); // 优先用真正的 '('
                } else if (!starStack.isEmpty()) {
                    starStack.pop(); // 没有 '(' 了，用 '*' 当 '('
                } else {
                    return false; // 前面既没有 '(' 也没有 '*'，这个 ')' 无法匹配
                }
            }
        }

        // 剩下的 '(' 用 '*' 当 ')' 来匹配：栈顶分别是最靠后的 '(' 和最靠后的 '*'
        // 如果最靠后的 '*' 都在这个 '(' 前面，就没有任何 '*' 能当它的右括号
        while (!leftStack.isEmpty() && !starStack.isEmpty()) {
            if (leftStack.pop() > starStack.pop()) {
                return false;
            }
        }

        // '(' 都匹配完了就有效，多余的 '*' 当空字符串；还有 '(' 剩下说明 '*' 不够用
        return leftStack.isEmpty();
    }

    /**
     * 贪心
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 使用贪心的思想，可以将空间复杂度降到 O(1)。
     * 从左到右遍历字符串，遍历过程中，未匹配的左括号数量可能会出现如下变化：
     * 如果遇到左括号，则未匹配的左括号数量加 1；
     * 如果遇到右括号，则需要有一个左括号和右括号匹配，因此未匹配的左括号数量减 1；
     * 如果遇到星号，由于星号可以看成左括号、右括号或空字符串，因此未匹配的左括号数量可能加 1、减 1 或不变。
     * <p>
     * 基于上述结论，可以在遍历过程中维护未匹配的左括号数量可能的最小值和最大值，根据遍历到的字符更新最小值和最大值：
     * 如果遇到左括号，则将最小值和最大值分别加 1；
     * 如果遇到右括号，则将最小值和最大值分别减 1；
     * 如果遇到星号，则将最小值减 1，将最大值加 1。
     * 任何情况下，未匹配的左括号数量必须非负，因此当最大值变成负数时，说明没有左括号可以和右括号匹配，返回 false。
     * 当最小值为 0 时，不应将最小值继续减少，以确保最小值非负。
     * 遍历结束时，所有的左括号都应和右括号匹配，因此只有当最小值为 0 时，字符串 s 才是有效的括号字符串。
     */
    public boolean solution3(String s) {
        int min = 0;
        int max = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                min++;
                max++;
            } else if (ch == ')') {
                min--;
                max--;
            } else {
                min--;
                max++;
            }
            // 说明右括号多了，没有左括号进行匹配
            if (max < 0) {
                return false;
            }
            // 未匹配的左括号数不能是负数，走到这里就是*太多了
            min = Math.max(0, min);
        }
        return min == 0;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
