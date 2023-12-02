package 转变日期格式;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * 给你一个字符串 date ，它的格式为 Day Month Year ，其中：
 *
 * Day 是集合 {"1st", "2nd", "3rd", "4th", ..., "30th", "31st"} 中的一个元素。
 * Month 是集合 {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"} 中的一个元素。
 * Year 的范围在 ​[1900, 2100] 之间。
 * 请你将字符串转变为 YYYY-MM-DD 的格式，其中：
 *
 * YYYY 表示 4 位的年份。
 * MM 表示 2 位的月份。
 * DD 表示 2 位的天数
 *
 * 示例1：
 * 输入：date = "20th Oct 2052"
 * 输出："2052-10-20"
 *
 * 示例2：
 * 输入：date = "6th Jun 1933"
 * 输出："1933-06-06"
 *
 * 示例3：
 * 输入：date = "26th May 1960"
 * 输出："1960-05-26"
 *
 * 提示：
 * 给定日期保证是合法的，所以不需要处理异常输入。
 *
 *
 *
 * @author Garden
 * @date: 2023/12/2 10:39
 */
public class Solution350 {

    private static final Map<String, String> months = new HashMap<String, String>(){
        {
            put("Jan", "01");
            put("Feb", "02");
            put("Mar", "03");
            put("Apr", "04");
            put("May", "05");
            put("Jun", "06");
            put("Jul", "07");
            put("Aug", "08");
            put("Sep", "09");
            put("Oct", "10");
            put("Nov", "11");
            put("Dec", "12");
        }
    };

    public String reformatDate(String date) {
        String[] dateParts = date.split(" ");
        StringBuffer ans = new StringBuffer();
        String day = dateParts[0].length() == 3 ? "0".concat(dateParts[0].substring(0, 1)) : dateParts[0].substring(0, 2);
        return ans.append(dateParts[2]).append("-")
                .append(months.get(dateParts[1])).append("-")
                .append(day).toString();
    }

}
