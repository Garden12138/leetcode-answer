package 比较含退格的字符串;

import java.util.Stack;

/**
 * 给定 s 和 t 两个字符串，当它们分别被输入到空白的文本编辑器后，如果两者相等，返回 true 。# 代表退格字符。
 *
 * 注意：如果对空文本输入退格字符，文本继续为空。
 *
 * 示例1：
 * 输入：s = "ab#c", t = "ad#c"
 * 输出：true
 * 解释：s 和 t 都会变成 "ac"。
 *
 * 示例2：
 * 输入：s = "ab##", t = "c#d#"
 * 输出：true
 * 解释：s 和 t 都会变成 ""。
 *
 * 示例3：
 * 输入：s = "a#c", t = "b"
 * 输出：false
 * 解释：s 会变成 "c"，但 t 仍然是 "b"。
 *
 * 提示：
 * 1 <= s.length, t.length <= 200
 * s 和 t 只含有小写字母以及字符 '#'
 *
 * @author Garden
 * @date: 2023/3/7 21:15
 */
public class Solution98 {

    public boolean backspaceCompare(String s, String t) {
        Stack<Character> sStack = new Stack<>();
        Stack<Character> tStack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != '#') {
                sStack.push(c);
            } else {
                if (!sStack.isEmpty()) {
                    sStack.pop();
                }
            }
        }
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (c != '#') {
                tStack.push(c);
            } else {
                if (!tStack.isEmpty()) {
                    tStack.pop();
                }
            }
        }
        if (sStack.size() != tStack.size()) {
            return false;
        }
        while (!sStack.isEmpty()) {
            if (sStack.pop() != tStack.pop()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Solution98 solution98 = new Solution98();
        System.out.println("示例1：" + solution98.backspaceCompare("ab#c", "ad#c"));
        System.out.println("示例2：" + solution98.backspaceCompare("ab##", "c#d#"));
        System.out.println("示例3：" + solution98.backspaceCompare("a#c", "b"));
    }

}
