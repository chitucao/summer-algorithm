//编写一个函数，其作用是将输入的字符串反转过来。输入字符串以字符数组 s 的形式给出。 
//
// 不要给另外的数组分配额外的空间，你必须原地修改输入数组、使用 O(1) 的额外空间解决这一问题。 
//
// 
//
// 示例 1： 
//
// 
//输入：s = ["h","e","l","l","o"]
//输出：["o","l","l","e","h"]
// 
//
// 示例 2： 
//
// 
//输入：s = ["H","a","n","n","a","h"]
//输出：["h","a","n","n","a","H"] 
//
// 
//
// 提示： 
//
// 
// 1 <= s.length <= 10⁵ 
// s[i] 都是 ASCII 码表中的可打印字符 
// 
// Related Topics 递归 双指针 字符串 👍 497 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：遍历中点交换
 * 解法2：双指针
 */
class Solution {
    public void reverseString(char[] s) {
        solution0(s);
    }

    /**
     * 遍历中点前后交换
     * 时间复杂度O(n)
     * 空间复杂度O(1)
     */
    public void solution1(char[] s) {
        for (int i = 0; i < s.length / 2; i++) {
            // 注意这里是n-i-1
            swap(s, i, s.length - i - 1);
        }
    }

    /**
     * 双指针
     * 时间复杂度O(n)
     * 空间复杂度O(1)
     */
    public void solution2(char[] s) {
        int left = 0;
        int right = s.length - 1;
        while (left < right) {
            swap(s, left, right);
            left++;
            right--;
        }
    }

    public void solution0(char[] s) {
        if (s == null || s.length <= 1) {
            return;
        }

        int n = s.length;
        int l = 0;
        int r = n - 1;
        while (l < r) {
            char temp = s[l];
            s[l] = s[r];
            s[r] = temp;
            l ++;
            r--;
        }
    }


    private void swap(char[] s, int p, int q) {
        char temp = s[p];
        s[p] = s[q];
        s[q] = temp;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
