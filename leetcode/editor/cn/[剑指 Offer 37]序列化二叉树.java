//请实现两个函数，分别用来序列化和反序列化二叉树。
//
// 你需要设计一个算法来实现二叉树的序列化与反序列化。这里不限定你的序列 / 反序列化算法执行逻辑，你只需要保证一个二叉树可以被序列化为一个字符串并且将这个字
//符串反序列化为原始的树结构。
//
// 提示：输入输出格式与 LeetCode 目前使用的方式一致，详情请参阅 LeetCode 序列化二叉树的格式。你并非必须采取这种方式，你也可以采用其他的方
//法解决这个问题。
//
//
//
// 示例：
//
//
//输入：root = [1,2,3,null,null,4,5]
//输出：[1,2,3,null,null,4,5]
//
//
//
//
// 注意：本题与主站 297 题相同：https://leetcode-cn.com/problems/serialize-and-deserialize-
//binary-tree/
// Related Topics 树 深度优先搜索 广度优先搜索 设计 字符串 二叉树 👍 266 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode(int x) { val = x; }
 * }
 */

import java.util.*;
import java.util.stream.Stream;

//public class TreeNode {
//    int val;
//    TreeNode left;
//    TreeNode right;
//
//    TreeNode(int x) {
//        val = x;
//    }
//}

/**
 * 解法1：先序遍历 + 递归深度优先
 * 解法2：括号表示编码 + 递归下降解码
 */
public class Codec {

//    // Encodes a tree to a single string.
//    public String serialize(TreeNode root) {
//
//    }
//
//    // Decodes your encoded data to tree.
//    public TreeNode deserialize(String data) {
//
//    }

    /**
     * 先序遍历+递归深度优先
     * 时间复杂度 O(n)   每个节点访问一次
     * 空间复杂度 O(n)
     * #思路
     * 这里编码和解码都是前序遍历
     * 1.递归先序遍历构建字符串，为空时构建为None；
     * 2.递归反序列化，先构建root节点，然后递归构建左右节点和维护关系；
     */
//    public String serialize(TreeNode root) {
//        return rserialize(root, "");
//    }
//
//    public TreeNode deserialize(String data) {
//        String[] dataArr = data.split(",");
//        // 这里注意需要使用一个可变的集合包装一下
//        List<String> dataList = new LinkedList<>(Arrays.asList(dataArr));
//        return rdeserialize(dataList);
//    }
//
//    private String rserialize(TreeNode root, String str) {
//        if (root == null) {
//            str += "None,";
//        } else {
//            str += String.valueOf(root.val) + ",";
//            // 递归的过程始终对当前的str做操作
//            str = rserialize(root.left, str);
//            str = rserialize(root.right, str);
//        }
//        return str;
//    }
//
//    private TreeNode rdeserialize(List<String> dataList) {
    // 根节点为空节点的特殊情况
//        if (dataList.get(0).equals("None")) {
//            dataList.remove(0);
//            return null;
//        }
//        TreeNode root = new TreeNode(Integer.valueOf(dataList.get(0)));
//        dataList.remove(0);  // 注意用完要删除
//        root.left = rdeserialize(dataList);
//        root.right = rdeserialize(dataList);
//        return root;
//    }


    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        return doSerialize("",root);
    }

    private String doSerialize(String str, TreeNode root) {
        if (root == null) {
            str += "None,";
            return str;
        }
        str += String.valueOf(root.val) + ",";
        str = doSerialize(str, root.left);
        str = doSerialize(str, root.right);
        return str;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        List<String> strs = new ArrayList<>(Arrays.asList(data.split(",")));
        return doDeserialize(strs);
    }

    private TreeNode doDeserialize(List<String> strs) {
        if (Objects.equals(strs.get(0), "None")) {
            strs.remove(0);
            return null;
        }
        int val = Integer.parseInt(strs.get(0));
        strs.remove(0);
        TreeNode root = new TreeNode(val);
        root.left = doDeserialize(strs);
        root.right = doDeserialize(strs);
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.deserialize(codec.serialize(root));
//leetcode submit region end(Prohibit modification and deletion)
