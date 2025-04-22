package top.chitucao.summerframework.algorithm.common;

/**
 * Node
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: Node.java, v 0.1 2025-04-22 16:49 chitucao Exp $$
 */
public class Node<E> {
    public E       value;
    public Node<E> left, right;

    public Node(E value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
}