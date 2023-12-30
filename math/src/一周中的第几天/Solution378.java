package 一周中的第几天;


import java.time.LocalDate;

/**
 * 给你一个日期，请你设计一个算法来判断它是对应一周中的哪一天。
 * <p>
 * 输入为三个整数：day、month 和 year，分别表示日、月、年。
 * <p>
 * 您返回的结果必须是这几个值中的一个 {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"}。
 * <p>
 * 示例1：
 * 输入：day = 31, month = 8, year = 2019
 * 输出："Saturday"
 * <p>
 * 示例2：
 * 输入：day = 18, month = 7, year = 1999
 * 输出："Sunday"
 * <p>
 * 示例3：
 * 输入：day = 15, month = 8, year = 1993
 * 输出："Sunday"
 * <p>
 * 提示：
 * 给出的日期一定是在 1971 到 2100 年之间的有效日期。
 *
 * @author Garden
 * @date: 2023/12/30 17:01
 */
public class Solution378 {


    private static final String[] week = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

    public String dayOfTheWeek(int day, int month, int year) {
        // 蔡勒公式
        if (month <= 2) {
            month += 12;
            year--;
        }
        int quotient = year / 100;
        year = year % 100;
        return week[((Math.round(quotient / 4) - 2 * quotient + year + Math.round(year / 4) + Math.round((13 * (month + 1)) / 5) + day - 1) % 7 + 7) % 7];
    }

}
