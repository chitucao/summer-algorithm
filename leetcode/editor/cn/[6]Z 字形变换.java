//将一个给定字符串 s 根据给定的行数 numRows ，以从上往下、从左到右进行 Z 字形排列。 
//
// 比如输入字符串为 "PAYPALISHIRING" 行数为 3 时，排列如下： 
//
// 
//P   A   H   N
//A P L S I I G
//Y   I   R 
//
// 之后，你的输出需要从左往右逐行读取，产生出一个新的字符串，比如："PAHNAPLSIIGYIR"。 
//
// 请你实现这个将字符串进行指定行数变换的函数： 
//
// 
//string convert(string s, int numRows); 
//
// 
//
// 示例 1： 
//
// 
//输入：s = "PAYPALISHIRING", numRows = 3
//输出："PAHNAPLSIIGYIR"
// 
//示例 2：
//
// 
//输入：s = "PAYPALISHIRING", numRows = 4
//输出："PINALSIGYAHRPI"
//解释：
//P     I    N
//A   L S  I G
//Y A   H R
//P     I
// 
//
// 示例 3： 
//
// 
//输入：s = "A", numRows = 1
//输出："A"
// 
//
// 
//
// 提示： 
//
// 
// 1 <= s.length <= 1000 
// s 由英文字母（小写和大写）、',' 和 '.' 组成 
// 1 <= numRows <= 1000 
// 
// Related Topics 字符串 👍 1272 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：二维矩阵模拟
 */
class Solution {
    public String convert(String s, int numRows) {
        return solution3(s, numRows);
    }

    /**
     * 二维矩阵模拟
     * 时间复杂度 O(r * n)   r表示行数，n表示列数，主要是遍历二维矩阵的时间
     * 空间复杂度 O(r * n)
     */
    public String solution1(String s, int numRows) {
        int n = s.length();
        if (numRows == 1 || numRows >= n) {
            return s;
        }

        int t = 2 * numRows - 2;
        int numCols = (n + t - 1) / t * (numRows - 1);

        char[][] matrix = new char[numRows][numCols];
        int x = 0, y = 0;


        for (int i = 0; i < n; i++) {
            matrix[x][y] = s.charAt(i);
            if (i % t < numRows - 1) {
                ++x;
            } else {
                --x;
                ++y;
            }
        }

        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                if (matrix[i][j] != 0) {
                    ans.append(matrix[i][j]);
                }
            }
        }
        return ans.toString();
    }

    /**
     * 压缩矩阵空间
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public String solution2(String s, int numRows) {
        int n = s.length();
        if (numRows == 1 || numRows >= n) {
            return s;
        }

        int t = 2 * numRows - 2;

        StringBuilder[] matrix = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            matrix[i] = new StringBuilder();
        }

        int x = 0;
        for (int i = 0; i < n; i++) {
            matrix[x].append(s.charAt(i));
            if (i % t < numRows - 1) {
                ++x;
            } else {
                --x;
            }
        }

        StringBuilder ans = new StringBuilder();
        for (StringBuilder sb : matrix) {
            ans.append(sb);
        }
        return ans.toString();
    }

    /**
     * 数学规律
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 对于第一行和最后一行：公差为 2 * (n − 1) 的等差数列，首项是 i
     * 对于其他行：两个公差为 2 * (n − 1) 的等差数列交替排列，首项分别是 i 和 2 * n − i − 2
     */
    public String solution3(String s, int numRows) {
        int n = s.length();
        if (numRows == 1 || numRows >= n) {
            return s;
        }

        int t = 2 * numRows - 2;
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < numRows; i++) {
            if (i == 0 || i == numRows - 1) {
                for (int j = i; j < n; j += t) {
                    ans.append(s.charAt(j));
                }
            } else {
                for (int j = i, k = t - i; j < n || k < n; j += t, k += t) {
                    if (j < n) {
                        ans.append(s.charAt(j));
                    }
                    if (k < n) {
                        ans.append(s.charAt(k));
                    }
                }
            }
        }

        return ans.toString();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
