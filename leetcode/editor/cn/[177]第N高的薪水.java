//表: Employee
//
//
//+-------------+------+
//| Column Name | Type |
//+-------------+------+
//| id          | int  |
//| salary      | int  |
//+-------------+------+
//Id是该表的主键列。
//该表的每一行都包含有关员工工资的信息。
//
//
//
//
// 编写一个SQL查询来报告 Employee 表中第 n 高的工资。如果没有第 n 个最高工资，查询应该报告为 null 。
//
// 查询结果格式如下所示。
//
//
//
// 示例 1:
//
//
//输入:
//Employee table:
//+----+--------+
//| id | salary |
//+----+--------+
//| 1  | 100    |
//| 2  | 200    |
//| 3  | 300    |
//+----+--------+
//n = 2
//输出:
//+------------------------+
//| getNthHighestSalary(2) |
//+------------------------+
//| 200                    |
//+------------------------+
//
//
// 示例 2:
//
//
//输入:
//Employee 表:
//+----+--------+
//| id | salary |
//+----+--------+
//| 1  | 100    |
//+----+--------+
//n = 2
//输出:
//+------------------------+
//| getNthHighestSalary(2) |
//+------------------------+
//| null                   |
//+------------------------+
// Related Topics 数据库 👍 562 👎 0


//There is no code of Java type for this problem

/**
 * 解法1：子查询
 */
select (select distinct salary from employee order by salary desc limit N-1, 1) as secondhighestsalary

/**
 * 解法2：子查询统计
 * #思路
 * 1.有N-1个分数比其高的作为比较;
 * #Tip
 * 由于对每个薪水的where条件都执行一边子查询，注定效率低下；
 * 时间复杂度类似于O(n^2)
 */
select distinct a.salary from employee a where
(select count(distinct salary) from employee where salary>a.salary)=N-1;

/**
 * 解法3：自连接统计
 * （同上，这里相当于换一种写法）
 */
select a.salary from employee a join employee b on a.salary<=b.salary
group by a.salary having count(distinct b.salary)=N;
