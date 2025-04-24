//给定一个数字，我们按照如下规则把它翻译为字符串：0 翻译成 “a” ，1 翻译成 “b”，……，11 翻译成 “l”，……，25 翻译成 “z”。一个数字可
//能有多个翻译。请编程实现一个函数，用来计算一个数字有多少种不同的翻译方法。
//
//
//
// 示例 1:
//
// 输入: 12258
//输出: 5
//解释: 12258有5种不同的翻译，分别是"bccfi", "bwfi", "bczi", "mcfi"和"mzi"
//
//
//
// 提示：
//
//
// 0 <= num < 2³¹
//
// Related Topics 字符串 动态规划 👍 377 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：动态规划
 * 解法2：动态数组
 * <p>
 * #Plus
 * 牛客 BM69 把数字翻译成字符串 https://www.nowcoder.com/practice/046a55e6cd274cffb88fc32dba695668
 */
class Solution {
    public int translateNum(int num) {
        return solution0(num);
    }

    /**
     * 时间复杂度 O(n) n表示num的位数，所以也可以表示为 log(num)
     * 空间复杂度 O(1) 不过因为涉及到了字符串截取，所以空间复杂度也为 O(n)
     * <p>
     * #思路
     * 转移方程：考虑之前元素对当前元素的贡献，只有和i-1位元素合并或者不合并的情况
     * 1.当前元素单独翻译 f(i-1)
     * 2.当前元素和i-1位合并 f(i-2)
     * 总和：f(i) = f(i-1) + f(i-2){组合数字 >=10, <=25}
     */
    public int solution2(int num) {
        String str = String.valueOf(num);
        int n = str.length();

        int p = 0;  // i-2
        int q = 0;  // i-1
        int r = 1;

        for (int i = 0; i < n; i++) {
            // 先滚动
            p = q;
            q = r;

            r = 0;    // 注意这里的r = p + q，所以相加前需要前置置0
            r += q;   // r-1的元素每次都可以加上

            // 为0的时候只能加上前面的数，不用判断两个数
            if (i == 0) {
                continue;
            }

            // 截取i-1到i的两个元素，判断是否能够家上i-2这种情况
            String pre = str.substring(i - 1, i + 1);
            if (pre.compareTo("25") <= 0 && pre.compareTo("10") >= 0) {
                r += p;
            }
        }
        return r;
    }

    /**
     * 动态规划
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 到达当前这一步只有合并和不合并两种情况，分别考虑两种情况是否适合；
     * 动态规划数组初始化为n+1，0的位置可能会和后面的合并，所以初始化为1，1的位置如果为'0'就初始化为0，否则为1；
     * 1.如果当前为'0'，那么只有合并的情况，否则可以加上 dp[i-1]；
     * 2.如果前一位和当前位组合在[10,26]之内，可以考虑组合的情况；
     */
    public int plus1(String nums) {
        if (nums == null || nums.length() == 0) {
            return 0;
        }
        int n = nums.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;  // 因为和后面的元素合并也算一种解法，所以初始化为1
        dp[1] = nums.charAt(0) == '0' ? 0 : 1;

        for (int i = 2; i <= n; i++) {  // 注意n是字符串的后一位
            // 注意这里需要考虑到后一位为0，这个时候只有组合的情况了
            if (nums.charAt(i - 1) != '0') {
                dp[i] += dp[i - 1];
            }
            // 组合情况
            String str = nums.substring(i - 2, i);
            if (str.compareTo("10") >= 0 && str.compareTo("26") <= 0) {
                dp[i] += dp[i - 2];
            }
        }
        return dp[n];
    }

    public int solution0(int num) {
        String str = String.valueOf(num);
        int n = str.length();

        int p = 0;
        int q = 0;
        int r = 1;

        for (int i = 0; i < n; i++) {
            p = q;
            q = r;

            r = 0;
            r += q;

            if (i == 0) {
                continue;
            }

            String sub = str.substring(i - 1, i + 1);
            if (sub.compareTo("10") >= 0 && sub.compareTo("25") <= 0) {
                r += p;
            }

        }

        return r;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
