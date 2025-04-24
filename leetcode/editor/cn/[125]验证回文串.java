//给定一个字符串，验证它是否是回文串，只考虑字母和数字字符，可以忽略字母的大小写。 
//
// 说明：本题中，我们将空字符串定义为有效的回文串。 
//
// 
//
// 示例 1: 
//
// 
//输入: "A man, a plan, a canal: Panama"
//输出: true
//解释："amanaplanacanalpanama" 是回文串
// 
//
// 示例 2: 
//
// 
//输入: "race a car"
//输出: false
//解释："raceacar" 不是回文串
// 
//
// 
//
// 提示： 
//
// 
// 1 <= s.length <= 2 * 10⁵ 
// 字符串 s 由 ASCII 字符组成 
// 
// Related Topics 双指针 字符串 👍 424 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：碰撞双指针
 */
class Solution {
    public boolean isPalindrome(String s) {
        return solution0(s);
    }

    /**
     * 碰撞双指针
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 为null或者为空的特殊情况
     */
    public boolean solution1(String s) {
        if (s == null) {
            return false;
        }
        if (s.length() == 1) {
            return true;
        }
        char[] arr = s.toCharArray();
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            // 边缘trim
            while (left < right && !isABCOrNum(arr[left])) {
                left++;
            }
            while (left < right && !isABCOrNum(arr[right])) {
                right--;
            }
            // 字母的大小写相等x2 + 字母/数字相等
            // 这里分为字母大小写匹配和实际值（数字或相同字母）匹配的情况
            if (!(isABC(arr[left]) && isABC(arr[right]) && isABCEqual(arr[left], arr[right]) || arr[left] == arr[right])) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private boolean isABC(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    private boolean isABCOrNum(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }

    private boolean isABCEqual(char one, char another) {
        return one + 32 == another || one - 32 == another;  // 注意‘A’和‘a’相差32
    }


    public boolean solution0(String s) {
        if (s == null || s.length() <= 1) {
            return true;
        }

        int n = s.length();

        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            while (l < r && !isAbcOrNum(s.charAt(l))) {
                l++;
            }
            while (l < r && !isAbcOrNum(s.charAt(r))) {
                r--;
            }
            if (!((isAbc(s.charAt(l)) && isAbc(s.charAt(r)) && isAbcEQ(s.charAt(l), s.charAt(r))) || s.charAt(l) == s.charAt(r))) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    private boolean isAbcOrNum(char ch) {
        return (ch >= 'a' & ch <= 'z') || (ch >= 'A' & ch <= 'Z') || (ch >= '0' && ch <= '9');
    }

    private boolean isAbc(char ch) {
        return (ch >= 'a' & ch <= 'z') || (ch >= 'A' & ch <= 'Z');
    }

    private boolean isAbcEQ(char a, char b) {
        return a - b == 32 || a - b == -32;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
