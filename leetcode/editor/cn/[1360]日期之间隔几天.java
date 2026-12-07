//请你编写一个程序来计算两个日期之间隔了多少天。 
//
// 日期以字符串形式给出，格式为 YYYY-MM-DD，如示例所示。 
//
// 
//
// 示例 1： 
//
// 输入：date1 = "2019-06-29", date2 = "2019-06-30"
//输出：1
// 
//
// 示例 2： 
//
// 输入：date1 = "2020-01-15", date2 = "2019-12-31"
//输出：15
// 
//
// 
//
// 提示： 
//
// 
// 给定的日期是 1971 年到 2100 年之间的有效日期。 
// 
//
// Related Topics 数学 字符串 👍 76 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：天数相加
 */
class Solution {
    public int daysBetweenDates(String date1, String date2) {
        return solution2(date1, date2);
    }

    public int solution1(String date1, String date2) {
        return Math.abs(days(date1) - days(date2));
    }

    private int days(String date) {
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));

        int[] days = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
        if (isLeapYear(year)) {
            days[1] = 29;
        }
        int sumDays = 0;
        for (int i = 0; i < month - 1; i++) {
            sumDays += days[i];
        }
        for (int i = 1970; i < year; i++) {
            sumDays += isLeapYear(i) ? 366 : 365;
        }
        sumDays += day;
        return sumDays;
    }

    private boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    public int solution2(String date1, String date2) {
        return Math.abs(days2(date1) - days2(date2));
    }

    private int days2(String date) {
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));

        int[] days = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
        if (isLeapYear(year)) {
            days[1] = 29;
        }
        int sumDays = 0;
        for (int i = 0; i < month - 1; i++) {
            sumDays += days[i];
        }
        int leapYears = leapYears(year - 1);
        sumDays += leapYears * 366;
        sumDays += (year - 1 - leapYears) * 365;
        sumDays += day;
        return sumDays;
    }

    private int leapYears(int year) {
        return year / 4 - year / 100 + year / 400;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
