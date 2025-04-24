//给定一个非空整数数组，除了某个元素只出现一次以外，其余每个元素均出现两次。找出那个只出现了一次的元素。 
//
// 说明： 
//
// 你的算法应该具有线性时间复杂度。 你可以不使用额外空间来实现吗？ 
//
// 示例 1: 
//
// 输入: [2,2,1]
//输出: 1
// 
//
// 示例 2: 
//
// 输入: [4,1,2,1,2]
//输出: 4 
// Related Topics 位运算 数组 👍 2237 👎 0


import java.util.HashMap;
import java.util.Map;

/**
 * 解法1：位运算（异或）
 *
 * @other 260 只出现一次的数字III
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int singleNumber(int[] nums) {
        return solution0(nums);
    }

    /**
     * 位运算
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 异或运算的性质
     * 1.任何数和 0 做异或运算，结果仍然是原来的数，即 a⊕0=a。
     * 2.任何数和其自身做异或运算，结果是 0，即 a⊕a=0。
     * 3.异或运算满足交换律和结合律，即 a⊕b⊕a=b⊕a⊕a=b⊕(a⊕a)=b⊕0=b。
     * <p>
     * 2m+1个数异或，其中相同的数异或之后是0，最后只剩下一个数和0异或，根据性质1
     */
    public static int solution1(int[] nums) {
        int single = 0;
        for (int num : nums) {
            single ^= num;
        }
        return single;
    }

    /**
     * 思路1：集合（HashSet）存储数据，没有的则添加，已经有的则删除，最后只剩下一个
     * 思路2：哈希表（HashMap）遍历存储，遍历查询
     * 思路3：集合（HashSet）存储数据，然后取和的两倍，减去原始数组中元素的和
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public static int solution2(int[] nums) {
        return -1;
    }

    public int solution0(int[] nums) {
        int ans = 0;
        for (int num : nums) {
            ans ^= num;
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
