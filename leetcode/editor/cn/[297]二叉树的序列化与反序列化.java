//序列化是将一个数据结构或者对象转换为连续的比特位的操作，进而可以将转换后的数据存储在一个文件或者内存中，同时也可以通过网络传输到另一个计算机环境，采取相反方
//式重构得到原数据。 
//
// 请设计一个算法来实现二叉树的序列化与反序列化。这里不限定你的序列 / 反序列化算法执行逻辑，你只需要保证一个二叉树可以被序列化为一个字符串并且将这个字符串
//反序列化为原始的树结构。 
//
// 提示: 输入输出格式与 LeetCode 目前使用的方式一致，详情请参阅 LeetCode 序列化二叉树的格式。你并非必须采取这种方式，你也可以采用其他的
//方法解决这个问题。 
//
// 
//
// 示例 1： 
// 
// 
//输入：root = [1,2,3,null,null,4,5]
//输出：[1,2,3,null,null,4,5]
// 
//
// 示例 2： 
//
// 
//输入：root = []
//输出：[]
// 
//
// 示例 3： 
//
// 
//输入：root = [1]
//输出：[1]
// 
//
// 示例 4： 
//
// 
//输入：root = [1,2]
//输出：[1,2]
// 
//
// 
//
// 提示： 
//
// 
// 树中结点数在范围 [0, 10⁴] 内 
// -1000 <= Node.val <= 1000 
// 
//
// Related Topics 树 深度优先搜索 广度优先搜索 设计 字符串 二叉树 👍 1043 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

/**
 * 解法1：前序dfs pf
 * 解法2：层序bfs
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

    private final String SP   = ",";
    private final String NULL = "#";

    //    /**
    //     * 前序dfs
    //     * 时间复杂度 O(n)
    //     * 空间复杂度 O(n)
    //     */
    //    // Encodes a tree to a single string.
    //    public String serialize(TreeNode root) {
    //        StringBuilder sb = new StringBuilder();
    //        serialize(root, sb);
    //        return sb.toString();
    //    }
    //
    //    // 前序遍历
    //    private void serialize(TreeNode root, StringBuilder sb) {
    //        if (root == null) {
    //            sb.append(NULL).append(SP);
    //            return;
    //        }
    //        sb.append(root.val).append(SP);
    //        serialize(root.left, sb);
    //        serialize(root.right, sb);
    //    }
    //
    //    // Decodes your encoded data to tree.
    //    public TreeNode deserialize(String data) {
    //        Deque<String> queue = new ArrayDeque<>(Arrays.asList(data.split(SP)));
    //        return deserialize(queue);
    //    }
    //
    //    // 队列按序取
    //    private TreeNode deserialize(Deque<String> queue) {
    //        String val = queue.poll();
    //        if (Objects.equals(val, NULL)) {
    //            return null;
    //        }
    //        // 同时取三个
    //        TreeNode root = new TreeNode(Integer.parseInt(val));
    //        root.left = deserialize(queue);
    //        root.right = deserialize(queue);
    //        return root;
    //    }

    /**
     * 层序bfs
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路 注意这里的queue都是存放的TreeNode节点
     */
    public String serialize(TreeNode root) {
        if (root == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList(); // 这里要存空数据,所以不能用ArrayQueue
        queue.offer(root);

        // 注意这个queue会存空值，所以是不需要记录size的
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                sb.append(NULL).append(SP);
                continue;
            }
            sb.append(node.val).append(SP);
            queue.offer(node.left);
            queue.offer(node.right);
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        String[] vals = data.split(SP);
        TreeNode root = new TreeNode(Integer.parseInt(vals[0]));
        Queue<TreeNode> queue = new ArrayDeque();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty()) {
            // 这里的node肯定不是空的
            TreeNode node = queue.poll();
            if (!Objects.equals(NULL, vals[i])) {
                node.left = new TreeNode(Integer.parseInt(vals[i]));
                queue.offer(node.left);
            }
            i++;
            if (!Objects.equals(NULL, vals[i])) {
                node.right = new TreeNode(Integer.parseInt(vals[i]));
                queue.offer(node.right);
            }
            i++;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));
//leetcode submit region end(Prohibit modification and deletion)
