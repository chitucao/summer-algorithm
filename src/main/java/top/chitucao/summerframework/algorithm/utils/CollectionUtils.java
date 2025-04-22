package top.chitucao.summerframework.algorithm.utils;

import java.util.Collection;

/**
 * CollectionUtils
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: CollectionUtils.java, v 0.1 2025-04-18 13:16 chitucao Exp $$
 */
public class CollectionUtils {

    public static boolean isEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

}