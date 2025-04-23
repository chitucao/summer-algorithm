package top.chitucao.summerframework.algorithm;

import org.junit.Test;

import top.chitucao.summerframework.algorithm.linkedlist.DefaultLinkedList;
import top.chitucao.summerframework.algorithm.linkedlist.LinkedList;

/**
 * LinkedListTests
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: LinkedListTests.java, v 0.1 2025-04-23 15:20 chitucao Exp $$
 */
public class LinkedListTests {

    @Test
    public void testReverse() {
        LinkedList<Integer> linkedList = new DefaultLinkedList<>();
        for (int i = 0; i < 6; i++) {
            linkedList.addLast(i);
        }
        System.out.println(linkedList);

        linkedList.reverse();
        System.out.println(linkedList);

        linkedList.reverse();
        System.out.println(linkedList);
    }

    @Test
    public void testMid() {
        LinkedList<Integer> linkedList = new DefaultLinkedList<>();
        for (int i = 0; i < 6; i++) {
            linkedList.addLast(i);
        }
        System.out.println(linkedList);
        System.out.println(linkedList.mid().val);

        linkedList.removeFirst();
        System.out.println(linkedList);
        System.out.println(linkedList.mid().val);
    }

}