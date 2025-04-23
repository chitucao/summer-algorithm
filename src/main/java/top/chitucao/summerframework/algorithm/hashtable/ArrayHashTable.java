package top.chitucao.summerframework.algorithm.hashtable;

/**
 * ArrayHashTable
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: ArrayHashTable.java, v 0.1 2025-04-23 15:49 chitucao Exp $$
 */
public class ArrayHashTable<K, V> implements HashTable<K, V> {

    private static final int   DEFAULT_INITIAL_CAPACITY = 8;

    private static final float LOAD_FACTOR              = 0.75f;

    private Entry<K, V>[]      table;
    private int                size;
    private int                used;

    public ArrayHashTable() {
        //noinspection unchecked
        table = new Entry[DEFAULT_INITIAL_CAPACITY];
        this.size = 0;
        this.used = 0;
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
    public void put(K key, V val) {
        int index = hash(key);

        // 如果为空，创建一个哨兵节点
        if (table[index] == null) {
            table[index] = new Entry<>(null, null, null);
        }

        Entry<K, V> temp = table[index];

        // 新增节点
        if (temp.next == null) {
            temp.next = new Entry<>(key, val, null);
            used++;
            size++;
            // 扩容2倍
            if (used >= table.length * LOAD_FACTOR) {
                resize(table.length * 2);
            }
        } else {
            // 解决散列冲突
            do {
                temp = temp.next;

                // 覆盖
                if (temp.key == key) {
                    temp.val = val;
                    return;
                }

            } while (temp.next != null);

            temp.next = new Entry<>(key, val, temp);
            size++;
        }
    }

    @Override
    public V remove(K key) {
        int index = hash(key);
        Entry<K, V> pre = table[index];
        if (pre == null || pre.next == null) {
            return null;
        }
        Entry<K, V> hair = table[index];
        do {
            if (pre.next.key == key) {
                Entry<K, V> delNode = pre.next;
                pre.next = pre.next.next;
                size--;
                if (hair.next == null) {
                    used--;
                }
                if (size == table.length / 4 && table.length / 2 != 0) {
                    resize(table.length / 2);
                }
                return delNode.val;
            }
            pre = pre.next;
        } while (pre.next != null);
        return null;
    }

    @Override
    public boolean contains(K key) {
        return get(key) != null;
    }

    @Override
    public V get(K key) {
        int index = hash(key);
        Entry<K, V> pre = table[index];
        if (pre == null || pre.next == null) {
            return null;
        }
        while (pre.next != null) {
            if (pre.next.key == key) {
                return pre.next.val;
            }
            pre = pre.next;
        }
        return null;
    }

    private void resize(int newCapacity) {
        Entry<K, V>[] oldTable = table;
        //noinspection unchecked
        table = new Entry[newCapacity];
        used = 0;
        for (Entry<K, V> kvEntry : oldTable) {
            if (kvEntry == null || kvEntry.next == null) {
                continue;
            }
            Entry<K, V> entry = kvEntry;
            while (entry.next != null) {
                entry = entry.next;
                int index = hash(entry.key);
                if (table[index] == null) {
                    table[index] = new Entry<>(null, null, null);
                    used++;
                }
                table[index].next = new Entry<>(entry.key, entry.val, table[index].next);
            }
        }
    }

    private int hash(Object key) {
        int h;
        return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16) % table.length;
    }

    private static class Entry<K, V> {

        private K           key;

        private V           val;

        private Entry<K, V> next;

        public Entry(K key, V val, Entry<K, V> next) {
            this.key = key;
            this.val = val;
            this.next = next;
        }
    }

}