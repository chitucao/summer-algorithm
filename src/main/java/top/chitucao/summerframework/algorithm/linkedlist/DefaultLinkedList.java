package top.chitucao.summerframework.algorithm.linkedlist;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * DefaultLinkedList
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: DefaultLinkedList.java, v 0.1 2025-04-23 14:49 chitucao Exp $$
 */
public class DefaultLinkedList<E> implements LinkedList<E> {

//    static {
//        Map<Integer, Integer> map = new HashMap();
//
//        for (Map.Entry<Integer, Integer> integerIntegerEntry : map.entrySet()) {
//
//        }
//    }

    public Node<E> hair;
    public int     size;

    public DefaultLinkedList() {
        hair = new Node<>();
        size = 0;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void add(int index, E val) {
        addRangeCheck(index);
        Node<E> prev = hair;
        for (int i = 0; i < index; i++) {
            prev = prev.next;
        }
        prev.next = new Node<>(val, prev.next);
        size++;
    }

    @Override
    public void addFirst(E val) {
        add(0, val);
    }

    @Override
    public void addLast(E val) {
        add(size, val);
    }

    @Override
    public E get(int index) {
        rangeCheck(index);
        Node<E> cur = hair.next;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        return cur.val;
    }

    @Override
    public E getFirst() {
        return get(0);
    }

    @Override
    public E getLast() {
        return get(size - 1);
    }

    @Override
    public void set(int index, E val) {
        rangeCheck(index);
        Node<E> cur = hair.next;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        cur.val = val;
    }

    @Override
    public boolean contains(E val) {
        Node<E> cur = hair.next;
        while (cur != null) {
            if (Objects.equals(cur.val, val)) {
                return true;
            }
            cur = cur.next;
        }
        return true;
    }

    @Override
    public E remove(int index) {
        rangeCheck(index);
        Node<E> prev = hair;
        for (int i = 0; i < index; i++) {
            prev = prev.next;
        }

        Node<E> delNode = prev.next;
        prev.next = delNode.next;
        delNode.next = null;
        size--;
        return delNode.val;
    }

    @Override
    public E removeFirst() {
        return remove(0);
    }

    @Override
    public E removeLast() {
        return remove(size - 1);
    }

    @Override
    public void remove(E val) {
        Node<E> prev = hair;
        while (prev.next != null) {
            if (Objects.equals(prev.next.val, val)) {
                break;
            }
            prev = prev.next;
        }
        if (prev.next != null) {
            Node<E> delNode = prev.next;
            prev.next = delNode.next;
            delNode.next = null;
            size--;
        }
    }

    @Override
    public void clear() {
        hair.next = null;
        size = 0;
    }

    @Override
    public Node<E> mid() {
        if (hair.next == null || hair.next.next == null) {
            return hair.next;
        }

        Node<E> quickNode, slowNode;
        quickNode = slowNode = hair.next;

        // 注意偶数的情况是想返回中间的左边还是右边，这里是返回左边
        while (quickNode.next != null && quickNode.next.next != null) {
            quickNode = quickNode.next.next;
            slowNode = slowNode.next;
        }

        return slowNode;
    }

    @Override
    public void reverse() {
        //        Node<E> newHead = recurReverse(hair.next);
        Node<E> newHead = traverseReverse(hair.next);
        hair = new Node<>(null, newHead);
    }

    private Node<E> recurReverse(Node<E> head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node<E> next = head.next;
        Node<E> newHead = recurReverse(next);
        next.next = head;
        head.next = null;
        return newHead;
    }

    private Node<E> traverseReverse(Node<E> head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node<E> prev = head;
        Node<E> cur = head.next;
        Node<E> temp;
        while (cur != null) {
            temp = cur.next;
            cur.next = prev;
            prev = cur;
            cur = temp;
        }
        head.next = null;
        return prev;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LinkedList: ");
        for (Node<E> cur = hair.next; cur != null; cur = cur.next) {
            sb.append(cur.val).append("->");
        }
        sb.append("NULL");
        return sb.toString();
    }

    private void rangeCheck(int index) {
        if (index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException("index must >= 0 and < size");
        }
    }

    private void addRangeCheck(int index) {
        if (index < 0 || index > this.size) {
            throw new IndexOutOfBoundsException("add index must >= 0 and <= size");
        }
    }
}