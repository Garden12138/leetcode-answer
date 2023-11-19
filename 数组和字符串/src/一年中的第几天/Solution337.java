package 一年中的第几天;

/**
 * 给你一个字符串 date ，按 YYYY-MM-DD 格式表示一个 现行公元纪年法 日期。返回该日期是当年的第几天。
 * <p>
 * 示例1：
 * 输入：date = "2019-01-09"
 * 输出：9
 * 解释：给定日期是2019年的第九天。
 * <p>
 * 示例2：
 * 输入：date = "2019-02-10"
 * 输出：41
 * <p>
 * 提示：
 * date.length == 10
 * date[4] == date[7] == '-'，其他的 date[i] 都是数字
 * date 表示的范围从 1900 年 1 月 1 日至 2019 年 12 月 31 日
 *
 * @author Garden
 * @date: 2023/11/19 15:30
 */
public class Solution337 {

    public int dayOfYear(String date) {
        int ans = 0;
        int y = Integer.parseInt(date.substring(0, 4));
        int m = Integer.parseInt(date.substring(5, 7));
        int d = Integer.parseInt(date.substring(8, 10));
        int[] days = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (y % 400 == 0 || (y % 4 == 0 && y % 100 != 0)) {
            days[1]++;
        }
        for (int i = 0; i < m - 1; i++) {
            ans += days[i];
        }
        ans += d;
        return ans;
    }

}
