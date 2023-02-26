package Excel表列名称;

/**
 * 给你一个整数columnNumber ，返回它在 Excel 表中相对应的列名称
 *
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
 * 输入：columnNumber = 1
 * 输出："A"
 *
 * 示例2：
 * 输入：columnNumber = 28
 * 输出："AB"
 *
 * 示例3：
 * 输入：columnNumber = 701
 * 输出："ZY"
 *
 * 示例4：
 * 输入：columnNumber = 2147483647
 * 输出："FXSHRXW"
 *
 * 提示：
 * 1 <= columnNumber <= 231 - 1
 *
 * @author Garden
 * @date: 2023/2/26 15:18
 */
public class Solution91 {

    public String convertToTitle(int columnNumber) {
        if (columnNumber <= 0) {
            return "";
        }
        StringBuffer sb = new StringBuffer();
        // 循环 n = 26 * n + (c - 'A' + 1) 运算的逆运算
        while (columnNumber > 0) {
            columnNumber -= 1;
            sb.append((char) (columnNumber % 26 +'A'));
            columnNumber /= 26;
        }
        // 拼接结果为倒序字符故将其反转
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        Solution91 solution91 = new Solution91();
        System.out.println("示例1：" + solution91.convertToTitle(1));
        System.out.println("示例2：" + solution91.convertToTitle(28));
        System.out.println("示例3：" + solution91.convertToTitle(701));
        System.out.println("示例4：" + solution91.convertToTitle(2147483647));
    }

}
