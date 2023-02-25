package Excel表列序号;

/**
 * 给你一个字符串columnTitle ，表示 Excel 表格中的列名称。返回 该列名称对应的列序号。
 * 例如：
 * A -> 1
 * B -> 2
 * C -> 3
 * ...
 * Z -> 26
 * AA -> 27
 * AB -> 28
 * ...
 *
 * 示例1：
 * 输入: columnTitle = "A"
 * 输出: 1
 *
 * 示例2：
 * 输入: columnTitle = "AB"
 * 输出: 28
 *
 * 示例3：
 * 输入: columnTitle = "ZY"
 * 输出: 701
 *
 * 提示；
 * 1 <= columnTitle.length <= 7
 * columnTitle 仅由大写英文组成
 * columnTitle 在范围 ["A", "FXSHRXW"] 内
 *
 * @author Garden
 * @date: 2023/2/25 19:09
 */
public class Solution90 {

    public int titleToNumber(String columnTitle) {
        char[] chars = columnTitle.toCharArray();
        int res = 0;
        for (char c : chars) {
            int v = c - 'A' + 1;
            res = 26 * res + v;
        }
        return res;
    }

    public static void main(String[] args) {
        Solution90 solution90 = new Solution90();
        System.out.println("示例1：" + solution90.titleToNumber("A"));
        System.out.println("示例2：" + solution90.titleToNumber("AB"));
        System.out.println("示例3：" + solution90.titleToNumber("ZY"));
    }

}
