//给你一个整数数组 nums ，返回 nums[i] XOR nums[j] 的最大运算结果，其中 0 ≤ i ≤ j < n 。
//
//
//
//
//
// 示例 1：
//
//
//
//
//输入：nums = [3,10,5,25,2,8]
//输出：28
//解释：最大运算结果是 5 XOR 25 = 28.
//
// 示例 2：
//
//
//输入：nums = [14,70,53,83,49,91,36,80,92,51,66,70]
//输出：127
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 2 * 10⁵
// 0 <= nums[i] <= 2³¹ - 1
//
//
// Related Topics 位运算 字典树 数组 哈希表 👍 496 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：字典树
 *
 * @other 变形，求异或值等于一个数
 */
class Solution {
    public int findMaximumXOR(int[] nums) {
        return solution0(nums);
    }

    class Trie {
        Trie left;  // 表示0
        Trie right; // 表示1
    }

    Trie root = new Trie();

    /**
     * 字典树
     * 时间复杂度 O(nlogc) n次遍历，add和check是logc的复杂度，这里的C是2^31次方，所以logc约等于31
     * 空间复杂度 O(nlogc) n个数字，每个数字占用logc的空间
     * <p>
     * #思路
     * 当前数和前面的字典比较，从高位开始，和字典树异或求最大值；
     * 1.定义一个二叉树表示字典树，left不为空表示0，right不为空表示1；
     * 2.分别定义add运算和check运算，从30到0，加入字典；
     */
    public int solution1(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 1; i < n; i++) {
            add(nums[i - 1]);
            ans = Math.max(ans, check(nums[i]));
        }
        return ans;
    }

    // 根元素为虚拟节点，下一个元素为数字的最高位
    private void add(int num) {
        Trie cur = root;
        for (int i = 30; i >= 0; i--) {
            int bit = (num >> i) & 1;   // &1是为了只比较高位
            if (bit == 0) {
                if (cur.left == null) {
                    cur.left = new Trie();
                }
                cur = cur.left;
            } else {
                if (cur.right == null) {
                    cur.right = new Trie();
                }
                cur = cur.right;
            }
        }
    }

    private int check(int num) {
        Trie cur = root;
        int ans = 0;

        for (int i = 30; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (bit == 0) {
                if (cur.right != null) {
                    cur = cur.right;
                    ans = ans * 2 + 1;
                } else {
                    cur = cur.left;
                    ans = ans * 2;
                }
            } else {
                if (cur.left != null) {
                    cur = cur.left;
                    ans = ans * 2 + 1;
                } else {
                    cur = cur.right;
                    ans = ans * 2;
                }
            }
        }

        return ans;
    }

    public int solution0(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 1; i < n; i++) {
            add0(nums[i - 1]);
            ans = Math.max(ans, check0(nums[i]));
        }
        return ans;
    }

    private void add0(int num) {
        Trie cur = root;
        for (int i = 30; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (bit == 1) {
                if (cur.right == null) {
                    cur.right = new Trie();
                }
                cur = cur.right;
            } else {
                if (cur.left == null) {
                    cur.left = new Trie();
                }
                cur = cur.left;
            }
        }
    }

    private int check0(int num) {
        Trie cur = root;
        int ans = 0;
        for (int i = 30; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (bit == 1) {
                if (cur.left != null) {
                    ans = ans * 2 + 1;
                    cur = cur.left;
                } else {
                    ans = ans * 2;
                    cur = cur.right;
                }
            } else {
                if (cur.right != null) {
                    ans = ans * 2 + 1;
                    cur = cur.right;
                } else {
                    ans = ans * 2;
                    cur = cur.left;
                }
            }
        }
        return ans;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
