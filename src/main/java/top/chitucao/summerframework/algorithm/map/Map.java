package top.chitucao.summerframework.algorithm.map;

/**
 * Map
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: Map.java, v 0.1 2025-04-23 18:28 chitucao Exp $$
 */
public interface Map<K, V> {

    void add(K key, V value);

    V remove(K key);

    boolean contains(K key);

    V get(K key);

    void set(K key, V newValue);

    int getSize();

    boolean isEmpty();

}