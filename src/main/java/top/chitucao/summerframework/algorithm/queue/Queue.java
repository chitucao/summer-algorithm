package top.chitucao.summerframework.algorithm.queue;

/**
 * Queue
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: Queue.java, v 0.1 2025-04-23 16:09 chitucao Exp $$
 */
public interface Queue<E> {

    int getSize();

    boolean isEmpty();

    void enqueue(E element);

    E dequeue();

    E getFront();

}