package 小美的用户名;

import java.util.Scanner;

/**
 * 小美是美团的前端工程师，为了防止系统被恶意攻击，小美必须要在用户输入用户名之前做一个合法性检查，一个合法的用户名必须满足以下几个要求：
 *
 * 用户名的首字符必须是大写或者小写字母。
 * 用户名只能包含大小写字母，数字。
 * 用户名需要包含至少一个字母和一个数字。
 * 如果用户名合法，请输出 "Accept"，反之输出 "Wrong"。
 *
 * 格式：
 * 输入：
 * - 输入第一行包含一个正整数 T，表示需要检验的用户名数量。
 * - 接下来有 T 行，每行一个字符串 s，表示输入的用户名。
 * 输出：
 * - 对于每一个输入的用户名 s，请输出一行，即按题目要求输出一个字符串。
 *
 * 示例：
 * 输入：
 *      5
 *      Ooook
 *      Hhhh666
 *      ABCD
 *      Meituan
 *      6666
 * 输出：
 *      Wrong
 *      Accept
 *      Wrong
 *      Wrong
 *      Wrong
 *
 * Created by Garden on 3/23/21 3:00 PM
 */
public class Solution79 {

    public boolean isUpLetter(char c) {
        return c >= 65 && c <= 90;
    }

    public boolean isLowLetter(char c) {
        return c >= 97 && c <= 122;
    }

    public boolean isNumber(char c) {
        return c >= 48 && c <= 57;
    }

    public boolean isLegal(String s) {
        // 判空
        if (null == s || s.length() == 0) {
            return false;
        }
        // 转换为字符数组
        char[] chars = s.toCharArray();
        // 判断首字符是否为大写或小写字母
        char firstChar = chars[0];
        if (!isUpLetter(firstChar) && !isLowLetter(firstChar)) {
            return false;
        }
        // 遍历字符数组，判断每个字符是否合法
        int letterCount = 0, numberCount = 0;
        for(int i = 1; i < chars.length; i++) {
            if (isUpLetter(chars[i]) || isLowLetter(chars[i])) {
                letterCount++;
                continue;
            }else if (isNumber(chars[i])) {
                numberCount++;
                continue;
            }else {
                return false;
            }
        }
        // 判断字符是否至少包含一个数字或字母
        if (!(letterCount >= 1 && numberCount >= 1)) {
            return false;
        }
        return true;
    }

    public String isLegal(String s, String trueDesc, String falseDesc) {
        return isLegal(s) ? trueDesc : falseDesc;
    }

    public static void main(String[] args) {
        Solution79 solution79 = new Solution79();

        // 读取控制台每行数据
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();// 获取第一个键盘输入的整形数值
        String[] str = new String[n];// 用于存储n个字符串
        // 获取字符串
        for(int i = 0; i < n; i++){
            str[i] = sc.next();
        }

        for (int i = 0; i < n; i++) {
            System.err.println(solution79.isLegal(str[i],"Accept","Wrong"));
        }

    }

}
