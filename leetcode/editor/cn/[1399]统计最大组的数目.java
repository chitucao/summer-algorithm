//给你一个整数 n 。请你先求出从 1 到 n 的每个整数 10 进制表示下的数位和（每一位上的数字相加），然后把数位和相等的数字放到同一个组中。 
//
// 请你统计每个组中的数字数目，并返回数字数目并列最多的组有多少个。 
//
// 
//
// 示例 1： 
//
// 输入：n = 13
//输出：4
//解释：总共有 9 个组，将 1 到 13 按数位求和后这些组分别是：
//[1,10]，[2,11]，[3,12]，[4,13]，[5]，[6]，[7]，[8]，[9]。总共有 4 个组拥有的数字并列最多。
// 
//
// 示例 2： 
//
// 输入：n = 2
//输出：2
//解释：总共有 2 个大小为 1 的组 [1]，[2]。
// 
//
// 示例 3： 
//
// 输入：n = 15
//输出：6
// 
//
// 示例 4： 
//
// 输入：n = 24
//输出：5
// 
//
// 
//
// 提示： 
//
// 
// 1 <= n <= 10^4 
// 
//
// Related Topics 哈希表 数学 👍 73 👎 0

/**
 * 解法1：哈希表
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int countLargestGroup(int n) {
        return solution1(n);
    }

    /**
     * 哈希表
     * 时间复杂度 O(nlogn)
     * 空间复杂度 O(logn)
     */
    public int solution1(int n) {
        Map<Integer, Integer> cntMap = new HashMap<>();
        int maxCnt = 0;
        for (int i = 1; i <= n; i++) {
            // 注意这里需要将i赋值给临时变量num
            int key = 0, num = i;
            while (num != 0) {
                key += num % 10;
                num /= 10;
            }
            cntMap.put(key, cntMap.getOrDefault(key, 0) + 1);
            maxCnt = Math.max(maxCnt, cntMap.get(key));
        }

        int ans = 0;
        for (Integer value : cntMap.values()) {
            if (value == maxCnt) {
                ans++;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
