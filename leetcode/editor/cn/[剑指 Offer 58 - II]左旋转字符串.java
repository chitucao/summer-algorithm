//字符串的左旋转操作是把字符串前面的若干个字符转移到字符串的尾部。请定义一个函数实现字符串左旋转操作的功能。比如，输入字符串"abcdefg"和数字2，该函数
//将返回左旋转两位得到的结果"cdefgab"。 
//
// 
//
// 示例 1： 
//
// 输入: s = "abcdefg", k = 2
//输出: "cdefgab"
// 
//
// 示例 2： 
//
// 输入: s = "lrloseumgh", k = 6
//输出: "umghlrlose"
// 
//
// 
//
// 限制： 
//
// 
// 1 <= k < s.length <= 10000 
// 
// Related Topics 数学 双指针 字符串 👍 201 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：字符串切片     效率最高
 * 解法2：列表遍历拼接   只申请一次内存
 * 解法3：字符串遍历拼接（取模优化） 需申请多次内存，效率低下
 */
class Solution {
    public String reverseLeftWords(String s, int n) {
        return solution1(s, n);
    }

    /**
     * 字符串切片
     */
    public String solution1(String s, int n) {
        return s.substring(n, s.length()) + s.substring(0, n);
    }

    /**
     * 列表遍历拼接
     */
    public String solution2(String s, int n) {
        StringBuilder res = new StringBuilder();
        for (int i = n; i < s.length(); i++) {
            res.append(s.charAt(i));
        }
        for (int i = 0; i < n; i++) {
            res.append(s.charAt(i));
        }
        return res.toString();
    }

    public String solution3(String s, int n) {
        String res = "";
        for (int i = n; i < s.length() + n; i++) {
            res += (s.charAt(i % s.length()));
        }
        return res;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
