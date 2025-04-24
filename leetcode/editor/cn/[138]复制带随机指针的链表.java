//给你一个长度为 n 的链表，每个节点包含一个额外增加的随机指针 random ，该指针可以指向链表中的任何节点或空节点。 
//
// 构造这个链表的 深拷贝。 深拷贝应该正好由 n 个 全新 节点组成，其中每个新节点的值都设为其对应的原节点的值。新节点的 next 指针和 random 
//指针也都应指向复制链表中的新节点，并使原链表和复制链表中的这些指针能够表示相同的链表状态。复制链表中的指针都不应指向原链表中的节点 。 
//
// 例如，如果原链表中有 X 和 Y 两个节点，其中 X.random --> Y 。那么在复制链表中对应的两个节点 x 和 y ，同样有 x.random 
//--> y 。 
//
// 返回复制链表的头节点。 
//
// 用一个由 n 个节点组成的链表来表示输入/输出中的链表。每个节点用一个 [val, random_index] 表示： 
//
// 
// val：一个表示 Node.val 的整数。 
// random_index：随机指针指向的节点索引（范围从 0 到 n-1）；如果不指向任何节点，则为 null 。 
// 
//
// 你的代码 只 接受原链表的头节点 head 作为传入参数。 
//
// 
//
// 示例 1： 
//
// 
//
// 
//输入：head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
//输出：[[7,null],[13,0],[11,4],[10,2],[1,0]]
// 
//
// 示例 2： 
//
// 
//
// 
//输入：head = [[1,1],[2,1]]
//输出：[[1,1],[2,1]]
// 
//
// 示例 3： 
//
// 
//
// 
//输入：head = [[3,null],[3,0],[3,null]]
//输出：[[3,null],[3,0],[3,null]]
// 
//
// 
//
// 提示： 
//
// 
// 0 <= n <= 1000 
// -10⁴ <= Node.val <= 10⁴ 
// Node.random 为 null 或指向链表中的节点。 
// 
// Related Topics 哈希表 链表 👍 817 👎 0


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

import java.util.Map;
import java.util.HashMap;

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
