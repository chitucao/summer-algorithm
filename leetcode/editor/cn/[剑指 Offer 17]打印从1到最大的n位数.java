//输入数字 n，按顺序打印出从 1 到最大的 n 位十进制数。比如输入 3，则打印出 1、2、3 一直到最大的 3 位数 999。 
//
// 示例 1: 
//
// 输入: n = 1
//输出: [1,2,3,4,5,6,7,8,9]
// 
//
// 
//
// 说明： 
//
// 
// 用返回一个整数列表来代替打印 
// n 为正整数 
// 
// Related Topics 数组 数学 👍 190 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 1.正常打印
 * 2.大数打印 回溯+全排列
 */
class Solution {
    public int[] printNumbers(int n) {
        return solution2(n);
    }

    /**
     * 正常打印
     * 时间复杂度 O(10^n)  循环时间
     * 空间复杂度 O(1)
     */
    public int[] solution1(int n) {
        int end = (int) Math.pow(10, n) - 1;
        int[] res = new int[end];
        for (int i = 0; i < end; i++) {
            res[i] = i + 1;
        }
        return res;
    }


    /**
     * 回溯+大数全排列
     * 时间复杂度 O(10^n)
     * 空间复杂度 O(10^n)  字符数组的长度
     * #Tip
     * 这题主要考察的是大数问题
     * 1.任何数据类型大小都是有限的，所以需要考虑大数字符串拼接；
     * 2.通过字符串的全排列可以避免进位问题；
     * 3.需要注意排列中前面数字为0时需要删除，计算start的值；
     * 4.首位数字从1开始而不是从0开始，这时start = n-1；
     */
    int[] res;
    int count = 0;
    int nine = 0;

    int start;  //开始计入的数字，初始为n-1，个位数字
    int n;

    char[] num; // 临时拼接字符数组
    char[] loop = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};  // 整数字符排列

    public int[] solution2(int n) {
        this.n = n;
        res = new int[(int) Math.pow(10, n) - 1];
        num = new char[n];
        start = n - 1;
        dfs(0);
        return res;
    }

    private void dfs(int x) {
        if (x == n) {
            String s = String.valueOf(num).substring(start);
            if (!s.equals("0")) {
                res[count++] = Integer.parseInt(s);
            }
            if (n - start == nine) {
                start--;
            }
            return;
        }
        for (char c : loop) {
            if (c == '9') {
                nine++;
            }
            num[x] = c;
            dfs(x + 1);
        }
        nine--;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
