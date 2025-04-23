package top.chitucao.summerframework.algorithm.linkedlist;

/**
 * LinkedList
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: LinkedList.java, v 0.1 2025-04-23 14:32 chitucao Exp $$
 */
public interface LinkedList<E> {

    int getSize();

    boolean isEmpty();

    void add(int index, E val);

    void addFirst(E val);

    void addLast(E val);

    E get(int index);

    E getFirst();

    E getLast();

    void set(int index, E val);

    boolean contains(E val);

    E remove(int index);

    E removeFirst();

    E removeLast();

    void remove(E val);

    void clear();

    Node<E> mid();

    void reverse();

    public static class Node<E> {
        public E       val;
        public Node<E> next;

        public Node() {
            this(null, null);
        }

        public Node(E val) {
            this(val, null);
        }

        public Node(E val, Node<E> next) {
            this.val = val;
            this.next = next;
        }
    }

}