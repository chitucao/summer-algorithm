//表: Teams 
//
// 
//+-------------+---------+
//| Column Name | Type    |
//+-------------+---------+
//| team_name   | varchar |
//+-------------+---------+
//team_name 是此表的主键。
//此表的每一行都显示了团队的名称。
// 
//
// 
//
// 编写一个 SQL 查询，获取联赛中所有比赛。每两支球队进行两场比赛，其中一支球队是主队 home_team ，另一支是客场队 away_team。 按 任
//意顺序 返回结果表。 查询结果格式如下例所示。 
//
// 
//
// 示例 1: 
//
// 
//输入: 
//Teams 表:
//+-------------+
//| team_name   |
//+-------------+
//| Leetcode FC |
//| Ahly SC     |
//| Real Madrid |
//+-------------+
//输出: 
//+-------------+-------------+
//| home_team   | away_team   |
//+-------------+-------------+
//| Real Madrid | Leetcode FC |
//| Real Madrid | Ahly SC     |
//| Leetcode FC | Real Madrid |
//| Leetcode FC | Ahly SC     |
//| Ahly SC     | Real Madrid |
//| Ahly SC     | Leetcode FC |
//+-------------+-------------+
//解释: 该联赛的所有比赛都列在表格中。
// 
//
// Related Topics 数据库 👍 2 👎 0


//There is no code of Java type for this problem