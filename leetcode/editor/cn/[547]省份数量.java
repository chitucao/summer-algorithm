//
// 
// 有 n 个城市，其中一些彼此相连，另一些没有相连。如果城市 a 与城市 b 直接相连，且城市 b 与城市 c 直接相连，那么城市 a 与城市 c 间接相连
//。 
//
// 省份 是一组直接或间接相连的城市，组内不含其他没有相连的城市。 
//
// 给你一个 n x n 的矩阵 isConnected ，其中 isConnected[i][j] = 1 表示第 i 个城市和第 j 个城市直接相连，而 
//isConnected[i][j] = 0 表示二者不直接相连。 
//
// 返回矩阵中 省份 的数量。 
//
// 
//
// 示例 1： 
//
// 
//输入：isConnected = [[1,1,0],[1,1,0],[0,0,1]]
//输出：2
// 
//
// 示例 2： 
//
// 
//输入：isConnected = [[1,0,0],[0,1,0],[0,0,1]]
//输出：3
// 
//
// 
//
// 提示： 
//
// 
// 1 <= n <= 200 
// n == isConnected.length 
// n == isConnected[i].length 
// isConnected[i][j] 为 1 或 0 
// isConnected[i][i] == 1 
// isConnected[i][j] == isConnected[j][i] 
// 
// 
// 
// Related Topics 深度优先搜索 广度优先搜索 并查集 图 👍 641 👎 0


import top.dennyfly.datastructure.bobo.L11_Union_Find.UF;
import top.dennyfly.datastructure.bobo.L11_Union_Find.UnionFind3;

import javax.xml.crypto.Data;
import java.util.TreeSet;

//leetcode submit region begin(Prohibit modification and deletion)
class Solution {

    interface UF {
        int getSize();

        boolean isConnected(int p, int q);

        void unionElements(int p, int q);
    }

    class UnionFind1 implements UF {
        private int[] id;

        public UnionFind1(int size) {
            this.id = new int[size];
            for (int i = 0; i < size; i++) {
                id[i] = i;
            }
        }

        @Override
        public int getSize() {
            return id.length;
        }

        @Override
        public boolean isConnected(int p, int q) {
            return find(p) == find(q);
        }

        @Override
        public void unionElements(int p, int q) {
            int pId = find(p);
            int qId = find(q);
            for (int i = 0; i < id.length; i++) {
                if (id[i] == pId) {
                    id[i] = qId;
                }
            }
        }

        private int find(int p) {
            if (p < 0 || p >= id.length) {
                throw new IllegalArgumentException("p is out of index!");
            }
            return id[p];
        }
    }

    class UnionFind2 implements UF {

        private int[] parent;

        public UnionFind2(int size) {
            this.parent = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
            }
        }

        @Override
        public int getSize() {
            return parent.length;
        }

        @Override
        public boolean isConnected(int p, int q) {
            return find(p) == find(q);
        }

        @Override
        public void unionElements(int p, int q) {
            int pRoot = find(p);
            int qRoot = find(q);
            if (pRoot == qRoot) {
                return;
            }
            parent[pRoot] = qRoot;
        }

        private int find(int p) {
            if (p < 0 || p >= parent.length) {
                throw new IllegalArgumentException("input is out of index!");
            }
            while (p != parent[p]) {
                p = parent[p];
            }
            return p;
        }
    }

    class UnionFind3 implements UF {

        private int[] parent;
        private int[] sz;

        public UnionFind3(int size) {
            parent = new int[size];
            sz = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
                sz[i] = 1;
            }
        }

        @Override
        public int getSize() {
            return parent.length;
        }

        @Override
        public boolean isConnected(int p, int q) {
            return find(p) == find(q);
        }


        @Override
        public void unionElements(int p, int q) {
            int pParent = find(p);
            int qParent = find(q);

            if (sz[pParent] < sz[qParent]) {
                parent[pParent] = qParent;
                sz[qParent] += sz[pParent];
            } else {
                parent[qParent] = pParent;
                sz[pParent] += sz[qParent];
            }

        }

        private int find(int p) {
            if (p < 0 || p >= parent.length) {
                throw new IllegalArgumentException("input out of index");
            }
            while (p != parent[p]) {
                p = parent[p];
            }
            return p;
        }
    }

    class UnionFind4 implements UF {


        private int[] parent;
        private int[] rank;

        public UnionFind4(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
                rank[i] = 1;
            }
        }

        @Override
        public int getSize() {
            return parent.length;
        }

        @Override
        public boolean isConnected(int p, int q) {
            return find(p) == find(q);
        }

        @Override
        public void unionElements(int p, int q) {
            int pRoot = find(p);
            int qRoot = find(q);
            if (pRoot == qRoot) {
                return;
            }
            if (rank[pRoot] < rank[qRoot]) {
                parent[pRoot] = qRoot;
            } else if (rank[pRoot] > rank[qRoot]) {
                parent[qRoot] = pRoot;
            } else {
                parent[pRoot] = qRoot;
                rank[qRoot] += 1;
            }
        }

        private int find(int p) {
            if (p < 0 || p >= parent.length) {
                throw new IllegalArgumentException("input is out of index");
            }
            while (p != parent[p]) {
                p = parent[p];
            }
            return p;
        }
    }

    public int findCircleNum(int[][] isConnected) {
//        return solution3(isConnected);
        return solution4(isConnected);
    }

    // unionFind(arr)
    private int solution1(int[][] isConnected) {
        int n = isConnected.length;
        UnionFind1 uf = new UnionFind1(isConnected.length);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (isConnected[i][j] == 1) {
                    uf.unionElements(i, j);
                }
            }
        }

        TreeSet<Integer> set = new TreeSet<>();
//        for (int i : uf.id) {
//            set.add(i);
//        }
        for (int i = 0; i < isConnected.length; i++) {
            set.add(uf.find(i));
        }

        return set.size();
    }

    // unionFind(arrParent)
    private int solution2(int[][] isConnected) {
        int n = isConnected.length;
        UnionFind2 uf = new UnionFind2(isConnected.length);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (isConnected[i][j] == 1) {
                    uf.unionElements(i, j);
                }
            }
        }

        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < isConnected.length; i++) {
            set.add(uf.find(i));
        }
        return set.size();
    }

    // unionFind(arrParent with size)
    private int solution3(int[][] isConnected) {
        int n = isConnected.length;
        UnionFind3 uf = new UnionFind3(isConnected.length);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (isConnected[i][j] == 1) {
                    uf.unionElements(i, j);
                }
            }
        }

        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < isConnected.length; i++) {
            set.add(uf.find(i));
        }
        return set.size();
    }

    // unionFind(arrParent with rank)
    private int solution4(int[][] isConnected) {
        int n = isConnected.length;
        UnionFind4 uf = new UnionFind4(isConnected.length);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (isConnected[i][j] == 1) {
                    uf.unionElements(i, j);
                }
            }
        }

        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < isConnected.length; i++) {
            set.add(uf.find(i));
        }
        return set.size();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
