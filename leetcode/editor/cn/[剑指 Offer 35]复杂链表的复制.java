//请实现 copyRandomList 函数，复制一个复杂链表。在复杂链表中，每个节点除了有一个 next 指针指向下一个节点，还有一个 random 指针指
//向链表中的任意节点或者 null。
//
//
//
// 示例 1：
//
//
//
// 输入：head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
//输出：[[7,null],[13,0],[11,4],[10,2],[1,0]]
//
//
// 示例 2：
//
//
//
// 输入：head = [[1,1],[2,1]]
//输出：[[1,1],[2,1]]
//
//
// 示例 3：
//
//
//
// 输入：head = [[3,null],[3,0],[3,null]]
//输出：[[3,null],[3,0],[3,null]]
//
//
// 示例 4：
//
// 输入：head = []
//输出：[]
//解释：给定的链表为空（空指针），因此返回 null。
//
//
//
//
// 提示：
//
//
// -10000 <= Node.val <= 10000
// Node.random 为空（null）或指向链表中的节点。
// 节点数目不超过 1000 。
//
//
//
//
// 注意：本题与主站 138 题相同：https://leetcode-cn.com/problems/copy-list-with-random-
//pointer/
//
//
// Related Topics 哈希表 链表 👍 438 👎 0

import java.util.Map;
import java.util.HashMap;

//leetcode submit region begin(Prohibit modification and deletion)
/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

/**
 * 解法1：回溯+哈希表
 * 解法2：迭代+节点拆分
 */
class Solution {
    public Node copyRandomList(Node head) {
        return solution2(head);
    }

    /**
     * 回溯+哈希表
     * 时间复杂度 O(n)   访问一个节点时，至多访问其后续和随机节点一次，一共两次
     * 空间复杂度 O(n)
     */
    Map<Node, Node> cachedMap = new HashMap<>();

    public Node solution1(Node head) {
        if (head == null) {
            return head;
        }
        if (!cachedMap.containsKey(head)) {
            Node newHead = new Node(head.val);
            cachedMap.put(head, newHead);
            newHead.next = solution1(head.next);
            newHead.random = solution1(head.random);
        }
        return cachedMap.get(head);
    }

    /**
     * 迭代+节点拆分
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)   注意返回值不计入空间复杂度
     */
    public Node solution2(Node head) {
        if (head == null) {
            return head;
        }
        // 复制新节点
        for (Node node = head; node != null; node = node.next.next) {
            Node newNode = new Node(node.val);
            newNode.next = node.next;
            node.next = newNode;
        }
        // 复制新节点的random关系
        for (Node node = head; node != null; node = node.next.next) {
            Node newNode = node.next;
            newNode.random = (node.random != null) ? node.random.next : null;  //考虑random为空的情况
        }
        // 拆分新节点，恢复旧节点的引用关系
        Node newNode = head.next;
        for (Node node = head; node != null; node = node.next) {
            Node nodeNew = node.next;
            node.next = node.next.next;
            nodeNew.next = (nodeNew.next != null) ? nodeNew.next.next : null;   // 考虑最后一个节点的next为空的情况
        }
        return newNode;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
