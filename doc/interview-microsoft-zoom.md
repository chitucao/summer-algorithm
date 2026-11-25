# 微软 / Zoom（苏州）面试补充题单

数据抓取于 2026-11-24。「四个题单」指 IDEA 书签里的 **热题 HOT 100、精选 TOP 面试题、牛客高频 TOP200、牛客面试必刷 TOP101**，映射到力扣后去重共 278 题。「已通过」按力扣账号的提交记录判断。

## 结论

**四个题单当主干是够的，但微软还要补一批题；Zoom 不用另外准备题单。**

- **CodeTop 微软**（国内面经汇总，396 题、累计被考 1222 次）：四个题单覆盖了 71% 的考察次数。被考 ≥10 次的 26 题覆盖 25 题，≥5 次的 71 题覆盖 64 题，≥3 次的 128 题覆盖 100 题。
- **力扣企业题库·微软**：近 6 个月 102 题，四个题单覆盖 61 题；前 30 名只漏了 175、404、567（其中 175 是 SQL）。「全部」里频度第一档 139 题覆盖 112 题。
- **你的进度**：CodeTop 微软题按考察次数算已通过 72%，企业题库近 6 个月已通过 65/102。
- **最大的缺口是 450. 删除二叉搜索树中的节点**：CodeTop 微软被考 20 次，在微软题里排第 6，四个题单都没有，你也还没做。
- **Zoom**：公开数据很少。力扣企业题库只有 6 题，算法题都已通过；面经里的手撕题以简单、中等为主，比如反转链表、快排、全排列、表达式求值、LRU。面试更看重 Java 基础、数据库、分布式和项目。

建议顺序：先做第一节（四个题单里还没做、微软又常考的），再做第二节的 A 组，有余力再看 B 组、C 组。

## 一、四个题单里有、微软常考、但你还没做（24 题）

「CodeTop」列是该题在微软面经里出现的次数；「企业题库」列是力扣企业题库微软列表中的位置。

| 题号 | 题目 | 难度 | CodeTop | 企业题库 | 所在题单 |
|---|---|---|---|---|---|
| [560](https://leetcode.cn/problems/subarray-sum-equals-k/) | 和为 K 的子数组 | 中等 | 11 | 近6月 #12 | HOT100 |
| [207](https://leetcode.cn/problems/course-schedule/) | 课程表 | 中等 | 14 |  | HOT100、TOP面试 |
| [210](https://leetcode.cn/problems/course-schedule-ii/) | 课程表 II | 中等 | 8 |  | TOP面试、牛客200(NC218) |
| [134](https://leetcode.cn/problems/gas-station/) | 加油站 | 中等 |  | 近6月 #61，全部·第一档 | TOP面试、牛客200(NC235) |
| [384](https://leetcode.cn/problems/shuffle-an-array/) | 打乱数组 | 中等 | 4 |  | TOP面试 |
| [116](https://leetcode.cn/problems/populating-next-right-pointers-in-each-node/) | 填充每个节点的下一个右侧节点指针 | 中等 | 2 | 全部·第一档 | TOP面试 |
| [179](https://leetcode.cn/problems/largest-number/) | 最大数 | 中等 | 3 |  | TOP面试、牛客200(NC111) |
| [581](https://leetcode.cn/problems/shortest-unsorted-continuous-subarray/) | 最短无序连续子数组 | 中等 |  | 近6月 #60 | HOT100、牛客200(NC209) |
| [354](https://leetcode.cn/problems/russian-doll-envelopes/) | 俄罗斯套娃信封问题 | 困难 | 3 |  | 牛客200(NC153) |
| [718](https://leetcode.cn/problems/maximum-length-of-repeated-subarray/) | 最长重复子数组 | 中等 | 3 |  | 牛客200(NC127) |
| [222](https://leetcode.cn/problems/count-complete-tree-nodes/) | 完全二叉树的节点个数 | 中等 | 3 |  | 牛客200(NC84) |
| [166](https://leetcode.cn/problems/fraction-to-recurring-decimal/) | 分数到小数 | 中等 | 3 |  | TOP面试 |
| [130](https://leetcode.cn/problems/surrounded-regions/) | 被围绕的区域 | 中等 | 2 |  | TOP面试、牛客200(NC226) |
| [212](https://leetcode.cn/problems/word-search-ii/) | 单词搜索 II | 困难 |  | 全部·第一档 | TOP面试 |
| [218](https://leetcode.cn/problems/the-skyline-problem/) | 天际线问题 | 困难 |  | 全部·第一档 | TOP面试 |
| [285](https://leetcode.cn/problems/inorder-successor-in-bst/) | 二叉搜索树中的中序后继 | 中等 |  | 全部·第一档 | TOP面试 |
| [348](https://leetcode.cn/problems/design-tic-tac-toe/) | 设计井字棋 | 中等 |  | 全部·第一档 | TOP面试 |
| [137](https://leetcode.cn/problems/single-number-ii/) | 只出现一次的数字 II | 中等 | 2 |  | 牛客200(NC156) |
| [662](https://leetcode.cn/problems/maximum-width-of-binary-tree/) | 二叉树最大宽度 | 中等 | 2 |  | 牛客200(NC204) |
| [324](https://leetcode.cn/problems/wiggle-sort-ii/) | 摆动排序 II | 中等 | 2 |  | TOP面试 |
| [437](https://leetcode.cn/problems/path-sum-iii/) | 路径总和 III | 中等 | 2 |  | HOT100、牛客200(NC162) |
| [739](https://leetcode.cn/problems/daily-temperatures/) | 每日温度 | 中等 | 2 |  | HOT100、牛客200(NC208) |
| [443](https://leetcode.cn/problems/string-compression/) | 压缩字符串 | 中等 |  | 全部·第一档 | 牛客200(NC101) |
| [454](https://leetcode.cn/problems/4sum-ii/) | 四数相加 II | 中等 |  | 全部·第一档 | TOP面试 |

## 二、四个题单没有的微软题（未做 72 题）

另有 31 题同样不在四个题单里、但你已经通过，这里不列。SQL 题单独放在最后。

### A 组：面经高频（CodeTop ≥3 次，或两个来源都出现）— 21 题

| 题号 | 题目 | 难度 | CodeTop | 企业题库 | 备注 |
|---|---|---|---|---|---|
| [450](https://leetcode.cn/problems/delete-node-in-a-bst/) | 删除二叉搜索树中的节点 | 中等 | 20 |  |  |
| [567](https://leetcode.cn/problems/permutation-in-string/) | 字符串的排列 | 中等 | 4 | 近6月 #30 | 也在 NeetCode150 |
| [273](https://leetcode.cn/problems/integer-to-english-words/) | 整数转换英文表示 | 困难 | 5 | 全部·第一档 |  |
| [752](https://leetcode.cn/problems/open-the-lock/) | 打开转盘锁 | 中等 | 7 |  |  |
| [117](https://leetcode.cn/problems/populating-next-right-pointers-in-each-node-ii/) | 填充每个节点的下一个右侧节点指针 II | 中等 | 2 | 全部·第一档 | 也在 面试经典150 |
| [679](https://leetcode.cn/problems/24-game/) | 24 点游戏 | 困难 | 4 |  |  |
| [386](https://leetcode.cn/problems/lexicographical-numbers/) | 字典序排数 | 中等 | 4 |  |  |
| [428](https://leetcode.cn/problems/serialize-and-deserialize-n-ary-tree/) | 序列化和反序列化 N 叉树 | 困难 | 4 |  | 会员题；也在 精选算法200 |
| [1095](https://leetcode.cn/problems/find-in-mountain-array/) | 山脉数组中查找目标值 | 困难 | 4 |  |  |
| [456](https://leetcode.cn/problems/132-pattern/) | 132 模式 | 中等 | 2 | 近6月 #81 |  |
| [907](https://leetcode.cn/problems/sum-of-subarray-minimums/) | 子数组的最小值之和 | 中等 | 3 |  |  |
| [252](https://leetcode.cn/problems/meeting-rooms/) | 会议室 | 简单 | 3 |  | 会员题；也在 NeetCode150、精选算法200 |
| [1444](https://leetcode.cn/problems/number-of-ways-of-cutting-a-pizza/) | 切披萨的方案数 | 困难 | 3 |  |  |
| [706](https://leetcode.cn/problems/design-hashmap/) | 设计哈希映射 | 简单 | 3 |  |  |
| [486](https://leetcode.cn/problems/predict-the-winner/) | 预测赢家 | 中等 | 3 |  |  |
| [407](https://leetcode.cn/problems/trapping-rain-water-ii/) | 接雨水 II | 困难 | 3 |  |  |
| [974](https://leetcode.cn/problems/subarray-sums-divisible-by-k/) | 和可被 K 整除的子数组 | 中等 | 3 |  |  |
| [109](https://leetcode.cn/problems/convert-sorted-list-to-binary-search-tree/) | 有序链表转换二叉搜索树 | 中等 | 3 |  |  |
| [1233](https://leetcode.cn/problems/remove-sub-folders-from-the-filesystem/) | 删除子文件夹 | 中等 | 3 |  |  |
| [449](https://leetcode.cn/problems/serialize-and-deserialize-bst/) | 序列化和反序列化二叉搜索树 | 中等 | 3 |  |  |
| [37](https://leetcode.cn/problems/sudoku-solver/) | 解数独 | 困难 | 3 |  |  |

> CodeTop 上还有「补充题12. 二叉树的下一个节点」被考 6 次，力扣没有原题（即《剑指 Offer》第 8 题、牛客 JZ8），可以在牛客上做。

### B 组：企业题库近 6 个月常考、面经里少见的 — 13 题

这些题在面经里很少出现，可能来自在线笔试（OA），题目比较散，挑着做即可。

| 题号 | 题目 | 难度 | CodeTop | 企业题库 | 备注 |
|---|---|---|---|---|---|
| [306](https://leetcode.cn/problems/additive-number/) | 累加数 | 中等 | 1 | 近6月 #36 |  |
| [404](https://leetcode.cn/problems/sum-of-left-leaves/) | 左叶子之和 | 简单 |  | 近6月 #29 |  |
| [3633](https://leetcode.cn/problems/earliest-finish-time-for-land-and-water-rides-i/) | 最早完成陆地和水上游乐设施的时间 I | 简单 |  | 近6月 #31 |  |
| [1029](https://leetcode.cn/problems/two-city-scheduling/) | 两地调度 | 中等 |  | 近6月 #33 |  |
| [485](https://leetcode.cn/problems/max-consecutive-ones/) | 最大连续 1 的个数 | 简单 | 1 | 近6月 #57 |  |
| [2321](https://leetcode.cn/problems/maximum-score-of-spliced-array/) | 拼接数组的最大分数 | 困难 |  | 近6月 #41 |  |
| [2187](https://leetcode.cn/problems/minimum-time-to-complete-trips/) | 完成旅途的最少时间 | 中等 |  | 近6月 #42 |  |
| [2779](https://leetcode.cn/problems/maximum-beauty-of-an-array-after-applying-operation/) | 数组的最大美丽值 | 中等 |  | 近6月 #45 |  |
| [389](https://leetcode.cn/problems/find-the-difference/) | 找不同 | 简单 |  | 近6月 #47 |  |
| [1871](https://leetcode.cn/problems/jump-game-vii/) | 跳跃游戏 VII | 中等 |  | 近6月 #51 |  |
| [1406](https://leetcode.cn/problems/stone-game-iii/) | 石子游戏 III | 困难 |  | 近6月 #52 |  |
| [1563](https://leetcode.cn/problems/stone-game-v/) | 石子游戏 V | 困难 |  | 近6月 #56 |  |
| [343](https://leetcode.cn/problems/integer-break/) | 整数拆分 | 中等 |  | 近6月 #59 |  |

### C 组：有余力再看 — 38 题

CodeTop 只出现 2 次，或者只在企业题库「全部」的第一档里出现。

| 题号 | 题目 | 难度 | CodeTop | 企业题库 | 备注 |
|---|---|---|---|---|---|
| [513](https://leetcode.cn/problems/find-bottom-left-tree-value/) | 找树左下角的值 | 中等 | 1 | 全部·第一档 |  |
| [992](https://leetcode.cn/problems/subarrays-with-k-different-integers/) | K 个不同整数的子数组 | 困难 | 2 |  |  |
| [311](https://leetcode.cn/problems/sparse-matrix-multiplication/) | 稀疏矩阵的乘法 | 中等 | 2 |  | 会员题；也在 精选算法200 |
| [694](https://leetcode.cn/problems/number-of-distinct-islands/) | 不同岛屿的数量 | 中等 | 2 |  | 会员题；也在 精选算法200 |
| [365](https://leetcode.cn/problems/water-and-jug-problem/) | 水壶问题 | 中等 |  | 全部·第一档 |  |
| [60](https://leetcode.cn/problems/permutation-sequence/) | 排列序列 | 困难 | 2 |  |  |
| [470](https://leetcode.cn/problems/implement-rand10-using-rand7/) | 用 Rand7() 实现 Rand10() | 中等 | 2 |  |  |
| [174](https://leetcode.cn/problems/dungeon-game/) | 地下城游戏 | 困难 |  | 全部·第一档 |  |
| [701](https://leetcode.cn/problems/insert-into-a-binary-search-tree/) | 二叉搜索树中的插入操作 | 中等 | 2 |  |  |
| [797](https://leetcode.cn/problems/all-paths-from-source-to-target/) | 所有可能的路径 | 中等 | 2 |  |  |
| [133](https://leetcode.cn/problems/clone-graph/) | 克隆图 | 中等 | 2 |  | 也在 面试经典150、NeetCode150 |
| [510](https://leetcode.cn/problems/inorder-successor-in-bst-ii/) | 二叉搜索树中的中序后继 II | 中等 | 2 |  | 会员题；也在 精选算法200 |
| [452](https://leetcode.cn/problems/minimum-number-of-arrows-to-burst-balloons/) | 用最少数量的箭引爆气球 | 中等 |  | 全部·第一档 | 也在 面试经典150 |
| [1642](https://leetcode.cn/problems/furthest-building-you-can-reach/) | 可以到达的最远建筑 | 中等 | 2 |  |  |
| [1494](https://leetcode.cn/problems/parallel-courses-ii/) | 并行课程 II | 困难 | 2 |  |  |
| [968](https://leetcode.cn/problems/binary-tree-cameras/) | 监控二叉树 | 困难 | 2 |  |  |
| [1438](https://leetcode.cn/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/) | 绝对差不超过限制的最长连续子数组 | 中等 | 2 |  |  |
| [1983](https://leetcode.cn/problems/widest-pair-of-indices-with-equal-range-sum/) | 范围和相等的最宽索引对 | 中等 |  | 全部·第一档 | 会员题 |
| [1060](https://leetcode.cn/problems/missing-element-in-sorted-array/) | 有序数组中的缺失元素 | 中等 | 2 |  | 会员题；也在 精选算法200 |
| [419](https://leetcode.cn/problems/battleships-in-a-board/) | 棋盘上的战舰 | 中等 |  | 全部·第一档 |  |
| [435](https://leetcode.cn/problems/non-overlapping-intervals/) | 无重叠区间 | 中等 | 2 |  | 也在 NeetCode150 |
| [767](https://leetcode.cn/problems/reorganize-string/) | 重构字符串 | 中等 | 2 |  |  |
| [115](https://leetcode.cn/problems/distinct-subsequences/) | 不同的子序列 | 困难 | 2 |  | 也在 NeetCode150 |
| [848](https://leetcode.cn/problems/shifting-letters/) | 字母移位 | 中等 | 2 |  |  |
| [1035](https://leetcode.cn/problems/uncrossed-lines/) | 不相交的线 | 中等 | 2 |  |  |
| [1154](https://leetcode.cn/problems/day-of-the-year/) | 一年中的第几天 | 简单 | 2 |  |  |
| [333](https://leetcode.cn/problems/largest-bst-subtree/) | 最大二叉搜索子树 | 中等 |  | 全部·第一档 | 会员题；也在 精选算法200 |
| [1074](https://leetcode.cn/problems/number-of-submatrices-that-sum-to-target/) | 元素和为目标值的子矩阵数量 | 困难 | 2 |  |  |
| [785](https://leetcode.cn/problems/is-graph-bipartite/) | 判断二分图 | 中等 | 2 |  |  |
| [986](https://leetcode.cn/problems/interval-list-intersections/) | 区间列表的交集 | 中等 | 2 |  |  |
| [面试题 17.24](https://leetcode.cn/problems/max-submatrix-lcci/) | 最大子矩阵 | 困难 | 2 |  |  |
| [362](https://leetcode.cn/problems/design-hit-counter/) | 敲击计数器 | 中等 | 2 |  | 会员题；也在 精选算法200 |
| [1497](https://leetcode.cn/problems/check-if-array-pairs-are-divisible-by-k/) | 检查数组对是否可以被 k 整除 | 中等 | 2 |  |  |
| [223](https://leetcode.cn/problems/rectangle-area/) | 矩形面积 | 中等 | 2 |  |  |
| [759](https://leetcode.cn/problems/employee-free-time/) | 员工空闲时间 | 困难 | 2 |  | 会员题；也在 精选算法200 |
| [442](https://leetcode.cn/problems/find-all-duplicates-in-an-array/) | 数组中重复的数据 | 中等 | 2 |  |  |
| [863](https://leetcode.cn/problems/all-nodes-distance-k-in-binary-tree/) | 二叉树中所有距离为 K 的结点 | 中等 | 2 |  |  |
| [367](https://leetcode.cn/problems/valid-perfect-square/) | 有效的完全平方数 | 简单 |  | 全部·第一档 |  |

### SQL

微软近 6 个月的列表里有几道 SQL，Java 后端岗位可能会顺带问到：

| 题号 | 题目 | 难度 | 企业题库 | 账号状态 |
|---|---|---|---|---|
| [175](https://leetcode.cn/problems/combine-two-tables/) | 组合两个表 | 简单 | 近6月 #20 | 已通过 |
| [570](https://leetcode.cn/problems/managers-with-at-least-5-direct-reports/) | 至少有5名直接下属的经理 | 中等 | 近6月 #35 | 未做 |
| [596](https://leetcode.cn/problems/classes-with-at-least-5-students/) | 至少 5 名学生的课 | 简单 | 近6月 #44 | 已通过 |
| [181](https://leetcode.cn/problems/employees-earning-more-than-their-managers/) | 超过经理收入的员工 | 简单 | 全部·第一档 | 已通过 |
| [196](https://leetcode.cn/problems/delete-duplicate-emails/) | 删除重复的电子邮箱 | 简单 | 全部·第一档 | 已通过 |

## 三、Zoom

力扣企业题库「Zoom」全部只有 6 题；你自建的「Zoom」题单有 17 题（10 题已通过）。牛客、CSDN 上的 Zoom 面经（部分是苏州的）里出现过的手撕题也一并列在下面。

| 题号 | 题目 | 难度 | 来源 | 账号状态 | 在四个题单 |
|---|---|---|---|---|---|
| [1141](https://leetcode.cn/problems/user-activity-for-the-past-30-days-i/) | 查询近 30 天活跃用户数 I | 简单 | 企业题库；自建题单 | 未做 |  |
| [1142](https://leetcode.cn/problems/user-activity-for-the-past-30-days-ii/) | 查询近 30 天活跃用户数 II（会员） | 简单 | 企业题库；自建题单 | 未做 |  |
| [54](https://leetcode.cn/problems/spiral-matrix/) | 螺旋矩阵 | 中等 | 企业题库；自建题单 | 已通过 | 是 |
| [55](https://leetcode.cn/problems/jump-game/) | 跳跃游戏 | 中等 | 企业题库；自建题单 | 已通过 | 是 |
| [168](https://leetcode.cn/problems/excel-sheet-column-title/) | Excel 表列名称 | 简单 | 企业题库；自建题单 | 已通过 |  |
| [53](https://leetcode.cn/problems/maximum-subarray/) | 最大子数组和 | 中等 | 企业题库；自建题单 | 已通过 | 是 |
| [146](https://leetcode.cn/problems/lru-cache/) | LRU 缓存 | 中等 | 自建题单；国际站 Zoom 标签 | 已通过 | 是 |
| [212](https://leetcode.cn/problems/word-search-ii/) | 单词搜索 II | 困难 | 自建题单 | 未做 | 是 |
| [3](https://leetcode.cn/problems/longest-substring-without-repeating-characters/) | 无重复字符的最长子串 | 中等 | 自建题单 | 已通过 | 是 |
| [15](https://leetcode.cn/problems/3sum/) | 三数之和 | 中等 | 自建题单 | 已通过 | 是 |
| [103](https://leetcode.cn/problems/binary-tree-zigzag-level-order-traversal/) | 二叉树的锯齿形层序遍历 | 中等 | 自建题单 | 已通过 | 是 |
| [198](https://leetcode.cn/problems/house-robber/) | 打家劫舍 | 中等 | 自建题单 | 已通过 | 是 |
| [875](https://leetcode.cn/problems/koko-eating-bananas/) | 爱吃香蕉的珂珂 | 中等 | 自建题单 | 未做 |  |
| [994](https://leetcode.cn/problems/rotting-oranges/) | 腐烂的橘子 | 中等 | 自建题单 | 未做 |  |
| [51](https://leetcode.cn/problems/n-queens/) | N 皇后 | 困难 | 自建题单 | 已通过 | 是 |
| [269](https://leetcode.cn/problems/alien-dictionary/) | 火星词典（会员） | 困难 | 自建题单 | 未做 | 是 |
| [992](https://leetcode.cn/problems/subarrays-with-k-different-integers/) | K 个不同整数的子数组 | 困难 | 自建题单 | 未做 |  |
| [206](https://leetcode.cn/problems/reverse-linked-list/) | 反转链表 | 简单 | 面经：反转链表 | 已通过 | 是 |
| [912](https://leetcode.cn/problems/sort-an-array/) | 排序数组 | 中等 | 面经：手写快排，问为什么要随机选 pivot | 已通过 | 是 |
| [46](https://leetcode.cn/problems/permutations/) | 全排列 | 中等 | 面经：5 个数的全排列 | 已通过 | 是 |
| [227](https://leetcode.cn/problems/basic-calculator-ii/) | 基本计算器 II | 中等 | 面经：让 1+2*3 输出 7（运算符优先级） | 已通过 | 是 |
| [876](https://leetcode.cn/problems/middle-of-the-linked-list/) | 链表的中间结点 | 简单 | 面经：找链表中间节点 | 已通过 |  |
| [344](https://leetcode.cn/problems/reverse-string/) | 反转字符串 | 简单 | 面经：反转字符串 | 已通过 | 是 |
| [27](https://leetcode.cn/problems/remove-element/) | 移除元素 | 简单 | 面经：删除数组中等于 5 的数 | 已通过 |  |

- 面经里还出现过「给一个带 add/remove 的 List 类加上 undo/redo」，力扣没有原题，思路是用两个栈保存操作；1472. 设计浏览器历史记录可以拿来练手。
- 非算法部分常问：Spring 三级缓存、MySQL 隔离级别、Redis、RPC/Netty/Kafka、分库分表后按 id 查询、限流算法（固定窗口的缺点）、链路追踪、多活架构下的一致性，以及 RESTful 接口设计。

## 四、其他热门题单要不要刷

| 题单 | 题数 | 和四个题单重合 | 新增 | 新增中已通过 | 新增中未做 | 建议 |
|---|---|---|---|---|---|---|
| [面试经典 150](https://leetcode.cn/studyplan/top-interview-150/) | 150 | 110 | 40 | 20 | 20 | 可以加：力扣官方题单，新增题里有 117、97、452 这些微软题 |
| [NeetCode 150](https://neetcode.io/practice) | 150 | 114 | 36 | 8 | 28 | 不必整套刷：新增未做的题里，微软考得多的只有 567（已在第二节 A 组） |
| [Blind 75](https://neetcode.io/practice) | 75 | 64 | 11 | 3 | 8 | 不用：基本被四个题单覆盖 |
| [LeetCode 75](https://leetcode.cn/studyplan/leetcode-75/) | 75 | 28 | 47 | 6 | 41 | 不用：偏基础，跟微软关系大的只有 450（已在第二节 A 组） |

面试经典 150 里新增且未做的 20 题：

| 题号 | 题目 | 难度 | 微软相关 |
|---|---|---|---|
| [30](https://leetcode.cn/problems/substring-with-concatenation-of-all-words/) | 串联所有单词的子串 | 困难 |  |
| [52](https://leetcode.cn/problems/n-queens-ii/) | N 皇后 II | 困难 |  |
| [63](https://leetcode.cn/problems/unique-paths-ii/) | 不同路径 II | 中等 | CodeTop 1 次 |
| [68](https://leetcode.cn/problems/text-justification/) | 文本左右对齐 | 困难 |  |
| [97](https://leetcode.cn/problems/interleaving-string/) | 交错字符串 | 中等 | CodeTop 1 次，近6月 #67 |
| [117](https://leetcode.cn/problems/populating-next-right-pointers-in-each-node-ii/) | 填充每个节点的下一个右侧节点指针 II | 中等 | CodeTop 2 次，全部·第一档 |
| [133](https://leetcode.cn/problems/clone-graph/) | 克隆图 | 中等 | CodeTop 2 次 |
| [201](https://leetcode.cn/problems/bitwise-and-of-numbers-range/) | 数字范围按位与 | 中等 |  |
| [219](https://leetcode.cn/problems/contains-duplicate-ii/) | 存在重复元素 II | 简单 |  |
| [274](https://leetcode.cn/problems/h-index/) | H 指数 | 中等 |  |
| [373](https://leetcode.cn/problems/find-k-pairs-with-smallest-sums/) | 查找和最小的 K 对数字 | 中等 |  |
| [383](https://leetcode.cn/problems/ransom-note/) | 赎金信 | 简单 |  |
| [427](https://leetcode.cn/problems/construct-quad-tree/) | 建立四叉树 | 中等 |  |
| [433](https://leetcode.cn/problems/minimum-genetic-mutation/) | 最小基因变化 | 中等 |  |
| [452](https://leetcode.cn/problems/minimum-number-of-arrows-to-burst-balloons/) | 用最少数量的箭引爆气球 | 中等 | 全部·第一档 |
| [502](https://leetcode.cn/problems/ipo/) | IPO | 困难 |  |
| [530](https://leetcode.cn/problems/minimum-absolute-difference-in-bst/) | 二叉搜索树的最小绝对差 | 简单 |  |
| [637](https://leetcode.cn/problems/average-of-levels-in-binary-tree/) | 二叉树的层平均值 | 简单 | CodeTop 1 次 |
| [909](https://leetcode.cn/problems/snakes-and-ladders/) | 蛇梯棋 | 中等 |  |
| [918](https://leetcode.cn/problems/maximum-sum-circular-subarray/) | 环形子数组的最大和 | 中等 | CodeTop 1 次 |

## 五、微软面试的一些特点（来自面经）

- 每轮基本都要手写代码，面试官看重一次写对，并会要求你自己设计测试用例、讲清边界情况。
- 常见追问：先给出能用的解法，再要求优化复杂度。例如第 4 题的变体「求两个有序数组的第 k 小」，要求用二分做到对数复杂度。
- 设计类题目常见：LRU（146）、敲击计数器（362）、二叉搜索树迭代器（173）、带 getMax 的栈。
- CodeTop 可以按「最近考察」排序，面试前一周把微软最近被考的题过一遍。

## 数据来源

- [CodeTop](https://codetop.cc/home)：公司选「微软」。部门里的「苏州」筛选试过不生效，用的是微软全部数据。
- [力扣企业题库·微软](https://leetcode.cn/company/microsoft/)、[力扣企业题库·Zoom](https://leetcode.cn/company/zoom/)：需要会员，按出题频率排序。
- [面试经典 150 题](https://leetcode.cn/studyplan/top-interview-150/)、[LeetCode 75](https://leetcode.cn/studyplan/leetcode-75/)；NeetCode 150 / Blind 75 来自 [neetcode-gh/leetcode](https://github.com/neetcode-gh/leetcode) 的公开数据。
- 题号、中文题名对照：[doocs/leetcode](https://github.com/doocs/leetcode)。
- 面经：[微软（苏州）面试经历](https://progcz.com/posts/1638593506/)、[苏州微软 STCA 校招面经](https://www.nowcoder.com/discuss/353158853296594944)、[微软 STCA 苏州 2020 暑期实习](https://www.1point3acres.com/bbs/interview/software-engineer-610010.html)、[ZOOM 面经汇总](https://www.nowcoder.com/discuss/380879396637315072)、[Zoom WebTeam 面经](https://blog.csdn.net/CHN_ZHero/article/details/121018785)、[ZOOM 日常实习面经](https://www.nowcoder.com/discuss/432944039780974592)、[牛客 ZOOM 校招面经](https://www.nowcoder.com/enterprise/1051/interview)。
