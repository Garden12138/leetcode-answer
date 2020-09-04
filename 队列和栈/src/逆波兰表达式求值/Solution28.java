package 逆波兰表达式求值;

import java.util.Stack;

/**
 *
 * 根据 逆波兰表示法，求表达式的值。
 * 有效的运算符包括 +, -, *, / 。每个运算对象可以是整数，也可以是另一个逆波兰表达式。
 * 说明：
 * 整数除法只保留整数部分。
 * 给定逆波兰表达式总是有效的。换句话说，表达式总会得出有效数值且不存在除数为 0 的情况。
 *
 * 示例1：
 * 输入: ["2", "1", "+", "3", "*"]
 * 输出: 9
 * 解释: 该算式转化为常见的中缀算术表达式为：((2 + 1) * 3) = 9
 *
 * 示例2：
 * 输入: ["4", "13", "5", "/", "+"]
 * 输出: 6
 * 解释: 该算式转化为常见的中缀算术表达式为：(4 + (13 / 5)) = 6
 *
 * 示例3：
 * 输入: ["10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"]
 * 输出: 22
 * 解释:
 * 该算式转化为常见的中缀算术表达式为：
 * ((10 * (6 / ((9 + 3) * -11))) + 17) + 5
 * = ((10 * (6 / (12 * -11))) + 17) + 5
 * = ((10 * (6 / -132)) + 17) + 5
 * = ((10 * 0) + 17) + 5
 * = (0 + 17) + 5
 * = 17 + 5
 * = 22
 *
 * Created by Garden on 2020/9/4.
 */
public class Solution28 {

    public int evalRPN(String[] tokens) {
        //使用栈存储操作数，遍历数组，
        // 若为数字则入栈
        // 若为操作符则出栈操作数，运算完后再入栈

        Stack<String> stack = new Stack<>();
        for (String token : tokens) {
            if (isOp(token)){
                int right = Integer.valueOf(stack.pop());
                int left = Integer.valueOf(stack.pop());
                switch (token){
                    case "+" :
                        token = String.valueOf(left + right);
                        break;
                    case "-" :
                        token = String.valueOf(left - right);
                        break;
                    case "*" :
                        token = String.valueOf(left * right);
                        break;
                    case "/" :
                        token = String.valueOf(left / right);
                        break;
                    default:
                }
            }
            stack.push(token);
        }
        return Integer.valueOf(stack.pop());
    }

    public boolean isOp(String token){
        return "+".equals(token) || "-".equals(token) || "*".equals(token) || "/".equals(token) ? true : false;
    }

    public static void main(String[] args) {
        Solution28 solution28 = new Solution28();
        System.err.println(solution28.evalRPN(new String[]{"2", "1", "+", "3", "*"}));
    }

}
