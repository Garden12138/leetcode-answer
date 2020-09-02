package 有效括号;

import java.util.Stack;

/**
 * 给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串，判断字符串是否有效。
 * 有效字符串需满足：
 * 左括号必须用相同类型的右括号闭合。
 * 左括号必须以正确的顺序闭合。
 * 注意空字符串可被认为是有效字符串。
 *
 * 示例：
 * 输入: "()"
 * 输出: true
 *
 * 输入: "()[]{}"
 * 输出: true
 *
 * 输入: "(]"
 * 输出: false
 *
 * 输入: "([)]"
 * 输出: false
 *
 * 输入: "{[]}"
 * 输出: true
 *
 * Created by Garden on 2020/9/2.
 */
public class Solution26 {

    public boolean isValid(String s) {
        //空字符串，有效
        if (s.isEmpty()) {
            return true;
        }
        //遍历字符串，
        // 若遇到左括号则将对应的右括号入栈（使栈顶始终为最新左括号对应的右括号）
        // 若遇到右括号则弹出栈顶，比较是否相等，相等则继续，不相等则为无效括号
        Stack<Character> stack = new Stack<>();
        for (char e : s.toCharArray()) {
            if ('(' == e) {
                stack.push(')');
            }
            else if ('{' == e) {
                stack.push('}');
            }
            else if ('[' == e) {
                stack.push(']');
            }
            else if (stack.isEmpty() || stack.pop() != e) {
                return false;
            }
        }
        //若字符串遍历完毕，栈空（栈里的右括号都匹配上），则为有效括号
        return stack.isEmpty() ? true : false;
    }

    public static void main(String[] args) {
        Solution26 solution26 = new Solution26();
        System.err.println(solution26.isValid("{[]}"));
    }

}


