package LCP66最小展台数量;

/**
 *
 * 力扣嘉年华将举办一系列展览活动，后勤部将负责为每场展览提供所需要的展台。 已知后勤部得到了一份需求清单，记录了近期展览所需要的展台类型， demand[i][j] 表示第 i 天展览时第 j 个展台的类型。 在满足每一天展台需求的基础上，请返回后勤部需要准备的 最小 展台数量。
 *
 * 注意：
 *
 *     同一展台在不同天中可以重复使用。
 *
 * 示例1：
 * 输入：demand = ["acd","bed","accd"]
 * 输出：6
 * 解释： 第 0 天需要展台 a、c、d； 第 1 天需要展台 b、e、d； 第 2 天需要展台 a、c、c、d； 因此，后勤部准备 abccde 的展台，可以满足每天的展览需求;
 *
 * 示例2：
 * 输入：demand = ["abc","ab","ac","b"]
 * 输出：3
 *
 * 提示：
 * 1 <= demand.length,demand[i].length <= 100
 * demand[i][j] 仅为小写字母
 *
 *
 *
 * @author Garden
 * @date: 2023/6/19 20:22
 */
public class Solution201 {

    public int minNumBooths(String[] demand) {
        int[] charNum = new int[26];
        for (String de : demand) {
            int[] currCharNum = new int[26];
            for (int i = 0; i < de.length(); i++) {
                currCharNum[de.charAt(i) - 'a']++;
            }
            for (int i = 0; i < 26; i++) {
                charNum[i] = Math.max(charNum[i], currCharNum[i]);
            }
        }
        int ans = 0;
        for (int i = 0; i < 26; i++) {
            ans += charNum[i];
        }
        return ans;
    }

}
