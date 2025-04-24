//将一个 二叉搜索树 就地转化为一个 已排序的双向循环链表 。
//
// 对于双向循环列表，你可以将左右孩子指针作为双向循环链表的前驱和后继指针，第一个节点的前驱是最后一个节点，最后一个节点的后继是第一个节点。
//
// 特别地，我们希望可以 就地 完成转换操作。当转化完成以后，树中节点的左指针需要指向前驱，树中节点的右指针需要指向后继。还需要返回链表中最小元素的指针。
//
//
//
// 示例 1：
//
//
//输入：root = [4,2,5,1,3]
//
//
//输出：[1,2,3,4,5]
//
//解释：下图显示了转化后的二叉搜索树，实线表示后继关系，虚线表示前驱关系。
//
//
//
// 示例 2：
//
//
//输入：root = [2,1,3]
//输出：[1,2,3]
//
//
// 示例 3：
//
//
//输入：root = []
//输出：[]
//解释：输入是空树，所以输出也是空链表。
//
//
// 示例 4：
//
//
//输入：root = [1]
//输出：[1]
//
//
//
//
// 提示：
//
//
// -1000 <= Node.val <= 1000
// Node.left.val < Node.val < Node.right.val
// Node.val 的所有值都是独一无二的
// 0 <= Number of Nodes <= 2000
//
// Related Topics 栈 树 深度优先搜索 二叉搜索树 链表 二叉树 双向链表 👍 155 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：递归+中序遍历
 */
class Solution {
    public Node treeToDoublyList(Node root) {
        return solution0(root);
    }

    /**
     * 递归+中序遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 中序遍历，在遍历过程中更新pre节点和当前节点的关系，更新pre节点的位置后移；
     * 注意pre节点空的情况初始化head节点，最后更新head和pre的关系；
     */
    private Node pre;
    private Node head;

    public Node solution1(Node root) {
        // 特殊判断
        if (root == null) {
            return null;
        }

        // 中序遍历
        dfs(root);

        // 首尾节点
        head.left = pre;
        pre.right = head;

        return head;
    }

    private void dfs(Node cur) {
        if (cur == null) {
            return;
        }
        dfs(cur.left);
        if (pre != null) {
            pre.right = cur;
        } else {
            head = cur; // 初始化head节点
        }
        cur.left = pre; // pre.right指向需要判断，而cur.left指向不需要判断
        pre = cur;      // 更新pre的位置
        dfs(cur.right);
    }

    public Node solution0(Node root) {
        if (root == null) {
            return null;
        }

        dfs0(root);

        head.left = pre;
        pre.right = head;

        return head;
    }

    private void dfs0(Node root) {
        if (root == null) {
            return;
        }

        dfs0(root.left);

        if (pre == null) {
            head = root;
        } else {
            pre.right = root;
        }

        root.left = pre;

        pre = root;

        dfs0(root.right);
    }


}
//leetcode submit region end(Prohibit modification and deletion)
