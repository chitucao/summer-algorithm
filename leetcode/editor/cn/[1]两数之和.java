//给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target 的那 两个 整数，并返回它们的数组下标。
//
// 你可以假设每种输入只会对应一个答案。但是，数组中同一个元素在答案里不能重复出现。
//
// 你可以按任意顺序返回答案。
//
//
//
// 示例 1：
//
//
//输入：nums = [2,7,11,15], target = 9
//输出：[0,1]
//解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
//
//
// 示例 2：
//
//
//输入：nums = [3,2,4], target = 6
//输出：[1,2]
//
//
// 示例 3：
//
//
//输入：nums = [3,3], target = 6
//输出：[0,1]
//
//
//
//
// 提示：
//
//
// 2 <= nums.length <= 10⁴
// -10⁹ <= nums[i] <= 10⁹
// -10⁹ <= target <= 10⁹
// 只会存在一个有效答案
//
//
// 进阶：你可以想出一个时间复杂度小于 O(n²) 的算法吗？
// Related Topics 数组 哈希表 👍 12382 👎 0

import top.dennyfly.datastructure.bobo.L02_Arrays.Array;

import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：暴力两次遍历
 * 解法2：哈希映射两次遍历、一次遍历
 * 解法3：排序 + 碰撞双指针
 */
class Solution {
    public int[] twoSum(int[] nums, int target) {
        return solution0(nums, target);
    }

    /**
     * 暴力法 双重遍历
     * 时间复杂度O(n^2)
     * 空间复杂度O(1)
     */
    public int[] solution1(int[] nums, int target) {
        int[] arr = new int[2];
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    arr[0] = i;
                    arr[1] = j;
                    return arr;
                }
            }
        }
        return arr;
    }

    /**
     * 哈希表两次遍历
     * 时间复杂度O(n)
     * 空间复杂度O(n)
     * <p>
     * #思路
     * hashmap key存放数组元素的值，value存放索引
     */
    public int[] solution2(int[] nums, int target) {
        int[] arr = new int[2];
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int expectNum = target - nums[i];
            // 这里后面的判断用于防止使用了同一个位置的元素
            if (map.containsKey(expectNum) && map.get(expectNum) > i) {
                arr[0] = i;
                arr[1] = map.get(expectNum);
                return arr;
            }
        }
        return arr;
    }

    /**
     * 哈希表一次遍历
     * 时间复杂度O(n)
     * 空间复杂度O(n)
     */
    public int[] solution3(int[] nums, int target) {
        int[] arr = new int[2];
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int expectNum = target - nums[i];
            if (map.containsKey(expectNum)) {
                arr[0] = i;
                arr[1] = map.get(expectNum);
                return arr;
            }
            // 注意这个put放在后面
            map.put(nums[i], i);
        }
        return arr;
    }


    /**
     * 双指针
     * 先用hash表记录元素和元素的索引（注意同一个值的元素可能有多个索引，用list保存）
     * 然后对数组进行排序，然后用两个指针的和判断
     * 注意两个指针的和等于targt的情况 1.两个值不相等 2.值相等，两个指针不相等 3.两个指针相等（只有一个的同一个元素）
     * 时间复杂度 O(n*logn)
     * 空间复杂度 O(n)
     */
    public int[] solution4(int[] nums, int target) {
        int[] arr = new int[2];

        // key -> 元素值
        // value -> 元素索引下标
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!map.containsKey(nums[i])) {
                List<Integer> list = new ArrayList<>();
                list.add(i);
                map.put(nums[i], list);
            } else {
                List<Integer> list2 = map.get(nums[i]);
                list2.add(i);
                map.put(nums[i], list2);
            }
        }

        // 排序
        Arrays.sort(nums);

        // 两个指针操作
        int a = 0;
        int b = nums.length - 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[a] + nums[b] > target) {
                b--;
            } else if (nums[a] + nums[b] < target) {
                a++;
            } else {
                if (nums[a] != nums[b]) {
                    // 1.这里表示两个元素值不相等
                    // 注意这里要取排序前的索引
                    arr[0] = map.get(nums[a]).get(0);
                    arr[1] = map.get(nums[b]).get(0);
                    return arr;
                } else if (a != b) {
                    // 2.这里表示两个元素值相等但是位于不同的索引位置
                    List<Integer> list = map.get(nums[a]);
                    arr[0] = list.get(0);
                    arr[1] = list.get(1);
                    return arr;
                }
                // 到这里表示 a == b
                a++;
            }
        }
        return arr;
    }

    public int[] solution0(int[] nums, int target) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int sub = target - nums[i];
            if (map.containsKey(sub)) {
                return new int[]{map.get(sub), i};
            }
            map.put(nums[i], i);
        }
        return new int[2];
    }

}
//leetcode submit region end(Prohibit modification and deletion)
