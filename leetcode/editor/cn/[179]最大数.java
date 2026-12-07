//给定一组非负整数 nums，重新排列每个数的顺序（每个数不可拆分）使之组成一个最大的整数。 
//
// 注意：输出结果可能非常大，所以你需要返回一个字符串而不是整数。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [10,2]
//输出："210" 
//
// 示例 2： 
//
// 
//输入：nums = [3,30,34,5,9]
//输出："9534330"
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 100 
// 0 <= nums[i] <= 10⁹ 
// 
//
// Related Topics 贪心 数组 字符串 排序 👍 1072 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public String largestNumber(int[] nums) {
        return solution1(nums);
    }

    /**
     * 自定义字符串排序
     * 时间复杂度 O(nlogn * L)  L表示字符串的长度
     *
     */
    public String solution1(int[] nums) {
        String[] strs = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            strs[i] = String.valueOf(nums[i]);
        }
        // 降序，大的在前面
        Arrays.sort(strs, (a, b) -> (b + a).compareTo(a + b));
        // 这里也可以也不新建临时字符串，通过逐位比较的方式
        //        Arrays.sort(strs, this::compare);
        if (Objects.equals(strs[0], "0")) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str);
        }
        return sb.toString();
    }

    private int compare(String a, String b) {
        int la = a.length();
        int lb = b.length();
        for (int i = 0; i < la + lb; i++) {
            char x = i < la ? a.charAt(i) : b.charAt(i - la);
            char y = i < lb ? b.charAt(i) : a.charAt(i - lb);
            if (x != y) {
                return y - x;
            }
        }
        return 0;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
