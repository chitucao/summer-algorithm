//表: CoffeeShop 
//
// 
//+-------------+---------+
//| Column Name | Type    |
//+-------------+---------+
//| id          | int     |
//| drink       | varchar |
//+-------------+---------+
//id 是该表的主键。
//该表中的每一行都显示了订单 id 和所点饮料的名称。一些饮料行为 null。
// 
//
// 
//
// 编写一个 SQL 查询，将 drink 的 null 值替换为前面最近一行不为 null 的 drink。保证表第一行的 drink 不为 null。 
//
// 返回 与输入顺序相同的 结果表。 
//
// 查询结果格式示例如下。 
//
// 
//
// 示例 1: 
//
// 
//输入: 
//CoffeeShop 表:
//+----+------------------+
//| id | drink            |
//+----+------------------+
//| 9  | Mezcal Margarita |
//| 6  | null             |
//| 7  | null             |
//| 3  | Americano        |
//| 1  | Daiquiri         |
//| 2  | null             |
//+----+------------------+
//输出: 
//+----+------------------+
//| id | drink            |
//+----+------------------+
//| 9  | Mezcal Margarita |
//| 6  | Mezcal Margarita |
//| 7  | Mezcal Margarita |
//| 3  | Americano        |
//| 1  | Daiquiri         |
//| 2  | Daiquiri         |
//+----+------------------+
//解释: 
//对于 ID 6，之前不为空的值来自 ID 9。我们将 null 替换为 “Mezcal Margarita”。
//对于 ID 7，之前不为空的值来自 ID 9。我们将 null 替换为 “Mezcal Margarita”。
//对于 ID 2，之前不为空的值来自 ID 1。我们将 null 替换为 “Daiquiri”。
//请注意，输出中的行与输入中的行相同。
// 
//
// Related Topics 数据库 👍 3 👎 0


//There is no code of Java type for this problem