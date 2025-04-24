//编写一个函数来查找字符串数组中的最长公共前缀。
//
// 如果不存在公共前缀，返回空字符串 ""。
//
//
//
// 示例 1：
//
//
//输入：strs = ["flower","flow","flight"]
//输出："fl"
//
//
// 示例 2：
//
//
//输入：strs = ["dog","racecar","car"]
//输出：""
//解释：输入不存在公共前缀。
//
//
//
// 提示：
//
//
// 1 <= strs.length <= 200
// 0 <= strs[i].length <= 200
// strs[i] 仅由小写英文字母组成
//
// Related Topics 字符串 👍 2019 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：横向扫描（暴力遍历两两比较）
 * 解法2：纵向扫描
 * 解法3：分治
 */
class Solution {
    public String longestCommonPrefix(String[] strs) {
        return solution0(strs);
    }

    /**
     * 横向扫描（暴力遍历两两比较）
     * 时间复杂度 O(mn)  m：字符串平均长度 n：字符串数量
     * 空间复杂度 O(1)
     * #思路
     * 注意这里前缀长度为0的时候可以提前退出
     */
    public String solution1(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        int count = strs.length;
        String prefix = strs[0];
        for (int i = 1; i < count; i++) {
            prefix = twoCommonPrefix(prefix, strs[i]);
            // 为0就可以提前退出了
            if (prefix.length() == 0) {
                break;
            }
        }
        return prefix;
    }

    // 这里遍历最小的字符串长度，同时使用一个index自增记录长度
    private String twoCommonPrefix(String str1, String str2) {
        int minLen = Math.min(str1.length(), str2.length());
        int index = 0;
        while (index < minLen && str1.charAt(index) == str2.charAt(index)) {
            // 注意这样写会死循环
//            if (str1.charAt(index) == str2.charAt(index)) {
//                index++;    // 注意最后index会多出一位
//            }
            index++;
        }
        return str1.substring(0, index);
    }

    /**
     * 纵向扫描
     * 时间复杂度 O(mn)  m：字符串平均长度 n：字符串数量
     * 空间复杂度 O(1)
     * #思路
     * 遍历第一个字符串的长度，遍历每个位置的元素和后续字符串对应位置是否相等；
     * 1.若不相等或者超过后续字符串的长度，提前返回；
     * 2.否则说明遍历已经超过了超过了第一个字符串的长度，直接返回第一个字符串；
     */
    public String solution2(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        int count = strs.length;
        int n = strs[0].length();
        for (int i = 0; i < n; i++) {
            char ch = strs[0].charAt(i);
            for (int j = 1; j < count; j++) {
                if (strs[j].length() == i || strs[j].charAt(i) != ch) {
                    return strs[0].substring(0, i);
                }
            }
        }
        return strs[0];
    }

    /**
     * 分治
     * 时间复杂度 O(m*n)
     * 空间复杂度 O(mlog(n)) 递归层数log(n)，每层需要m的长度存储字符串
     */
    public String solution3(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        } else {
            return longestCommonPrefix(strs, 0, strs.length - 1);
        }
    }

    private String longestCommonPrefix(String[] strs, int l, int r) {
        // 只有自己和自己比较时，返回自己
        if (l >= r) {
            return strs[l];
        }
        int mid = l + (r - l) / 2;
        String prefixL = longestCommonPrefix(strs, l, mid);
        String prefixR = longestCommonPrefix(strs, mid + 1, r);
        return twoCommonPrefix(prefixL, prefixR);
    }

    /**
     * 二分查找
     * 时间复杂度 O(m*n*log(m))
     * 空间复杂度 O(1)
     * #思路
     * 1.找到最短的字符串长度，然后基于该长度进行二分查找比较；
     * 2.二分查找先从中点开始，判断每个字符串0到中点的一段是否都相等，然后向左或者向右推进；
     */
    public String solution4(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        int minLen = Integer.MAX_VALUE;
        for (String str : strs) {
            minLen = Math.min(minLen, str.length());
        }
        int l = 0;
        int r = minLen;
        while (l < r) { // 注意这里r是索引，对应length-1
            int mid = l + (r - l + 1) / 2;  // 本来是 r - 1 -l 这里就相当于将mid向右移动了一位，对应后面的substring
            if (isCommonPrefix(strs, mid)) {
                l = mid;    // 不理解这里为什么不是mid+1
            } else {
                r = mid - 1;
            }
        }
        return strs[0].substring(0, l);
    }

    // 注意这里索引不包含len
    private boolean isCommonPrefix(String[] strs, int len) {
        String str0 = strs[0].substring(0, len);
        int count = strs.length;
        for (int i = 1; i < count; i++) {
            String str = strs[i];
            for (int j = 0; j < len; j++) {
                if (str0.charAt(j) != str.charAt(j)) {
                    return false;
                }
            }
        }
        return true;
    }

    public String solution0(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        int n = strs.length;
        String prefix = strs[0];
        for (int i = 1; i < n; i++) {
            prefix = tcp(prefix, strs[i]);
            if (prefix.length() == 0) {
                break;
            }
        }
        return prefix;
    }

    private String tcp(String str1, String str2) {
        int n = Math.min(str1.length(), str2.length());
        int idx = 0;
        while (idx < n && str1.charAt(idx) == str2.charAt(idx)) {
            idx++;
        }
        return str1.substring(0, idx);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
