package top.chitucao.summerframework.algorithm.hashtable;

/**
 * HashTable
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: HashTable.java, v 0.1 2025-04-23 15:46 chitucao Exp $$
 */
public interface HashTable<K, V> {

    int getSize();

    boolean isEmpty();

    void put(K key, V val);

    V remove(K key);

    boolean contains(K key);

    V get(K key);
}