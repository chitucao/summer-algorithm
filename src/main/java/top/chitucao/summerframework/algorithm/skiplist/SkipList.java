package top.chitucao.summerframework.algorithm.skiplist;

/**
 * SkipList
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: SkipList.java, v 0.1 2025-04-22 17:45 chitucao Exp $$
 */
public interface SkipList<K, V> {

    int size();

    boolean isEmpty();

    V get(K key);

    V put(K key, V value);

    V remove(K key);
}