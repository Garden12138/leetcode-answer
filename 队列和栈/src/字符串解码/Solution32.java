package 字符串解码;

import java.util.Stack;
import java.util.regex.Pattern;

/**
 * 给定一个经过编码的字符串，返回它解码后的字符串。
 * 编码规则为: k[encoded_string]，表示其中方括号内部的 encoded_string 正好重复 k 次。注意 k 保证为正整数。
 * 你可以认为输入字符串总是有效的；输入字符串中没有额外的空格，且输入的方括号总是符合格式要求的。
 * 此外，你可以认为原始数据不包含数字，所有的数字只表示重复的次数 k ，例如不会出现像 3a 或 2[4] 的输入
 * <p>
 * 示例1：
 * 输入：s = "3[a]2[bc]"
 * 输出："aaabcbc"
 * <p>
 * 示例2：
 * 输入：s = "3[a2[c]]"
 * 输出："accaccacc"
 * <p>
 * 示例3：
 * 输入：s = "2[abc]3[cd]ef"
 * 输出："abcabccdcdcdef"
 * <p>
 * 示例4；
 * 输入：s = "abc3[cd]xyz"
 * 输出："abccdcdcdxyz"
 * <p>
 * Created by Garden on 2020/9/15.
 */
public class Solution32 {

    public String decodeString(String s) {
        //声明字符串栈，用于存储重复次数以及编码和解码的字符串
        Stack<String> strStack = new Stack<>();
        //声明字符栈，用于存储左括号对应的右括号
        Stack<Character> charStack = new Stack<>();
        //使用字符串数组进行遍历
        char[] arr = s.toCharArray();
        //声明返回字符串
        StringBuffer res = new StringBuffer();

        for (int index = 0; index < s.length(); index++) {
            if ('[' == s.charAt(index)) {
                charStack.push(']');
            } else if (']' == s.charAt(index)) {
                if (s.charAt(index) == charStack.peek()) {
                    charStack.pop();
                    StringBuffer str = new StringBuffer();
                    while (!strStack.isEmpty() && !isInteger(strStack.peek())) {
                        str.insert(0, strStack.pop());
                    }
                    int count = Integer.parseInt(strStack.pop());
                    String waitStr = str.toString();
                    str.delete(0, str.length());
                    System.err.println("待解码字符串：" + waitStr);
                    System.err.println("解码次数：" + count);
                    while (count > 0) {
                        str.insert(0, waitStr);
                        count--;
                    }
                    strStack.push(str.toString());
                    System.err.println("解码后进去栈的字符串：" + str.toString());
                }
            } else {
                if (isInteger(String.valueOf(s.charAt(index)))) {
                    StringBuffer number = new StringBuffer();
                    while (isInteger(String.valueOf(s.charAt(index)))) {
                        number.append(s.charAt(index++));
                    }
                    index--;
                    strStack.push(number.toString());
                    System.err.println("进栈的解码次数：" + number.toString());
                } else {
                    strStack.push(String.valueOf(s.charAt(index)));
                }
            }
        }
        while (!strStack.isEmpty()) {
            res.insert(0, strStack.pop());
        }
        return res.toString();
    }

    public boolean isInteger(String str) {
        for (int i = str.length(); --i >= 0; ) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Solution32 solution32 = new Solution32();
//        //aaabcbc
//        System.err.println(solution32.decodeString("3[a]2[bc]"));
//        //accaccacc
//        System.err.println(solution32.decodeString("3[a2[c]]"));
//        //abcabccdcdcdef
//        System.err.println(solution32.decodeString("2[abc]3[cd]ef"));
//        //abccdcdcdxyz
        System.err.println(solution32.decodeString("abc3[cd]xyz"));
//        System.err.println(solution32.decodeString("3[z]2[2[y]pq4[2[jk]e1[f]]]ef"));
    }

}
