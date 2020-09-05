package 逆波兰表达式求值;

import java.util.Stack;

/**
 * 优化版本
 * Created by Garden on 2020/9/5.
 */
public class Solution28Optimize {

    //栈实现
    //1.删除isOp方法，避免与switch形成二次判断操作符
    //2.栈的存储类型优化为Integer，避免出栈运算时进行多余的类型转换操作（String -> Integer）
    public int evalRPNByStack(String[] tokens) {
        //使用栈存储操作数，遍历数组，
        // 若为数字则入栈
        // 若为操作符则出栈操作数，运算完后再入栈
        Stack<Integer> stack = new Stack<>();
        Integer right;
        Integer left;
        for (String token : tokens) {
            switch (token){
                case "+" :
                    right = stack.pop();
                    left = stack.pop();
                    stack.push(right + left);
                    break;
                case "-" :
                    right = stack.pop();
                    left = stack.pop();
                    stack.push(right - left);
                    break;
                case "*" :
                    right = stack.pop();
                    left = stack.pop();
                    stack.push(right * left);
                    break;
                case "/" :
                    right = stack.pop();
                    left = stack.pop();
                    stack.push(right / left);
                    break;
                default:
                    stack.push(Integer.valueOf(token));
            }
        }
        return stack.pop().intValue();
    }

    //数组模拟栈实现
    //随机访问元素，减少入栈出栈判断
    public int evalRPNByArray(String[] tokens) {
        int[] arr = new int[(tokens.length / 2) + 1];
        int index = 0;
        for (String token : tokens) {
            switch (token) {
                case "+":
                    arr[index - 2] += arr[--index];
                    break;
                case "-":
                    arr[index - 2] -= arr[--index];
                    break;
                case "*":
                    arr[index - 2] *= arr[--index];
                    break;
                case "/":
                    arr[index - 2] /= arr[--index];
                    break;
                default:
                    arr[index++] = Integer.parseInt(token);
            }
        }
        return arr[0];
    }


    public static void main(String[] args) {
        Solution28Optimize solution28 = new Solution28Optimize();
        System.err.println(solution28.evalRPNByStack(new String[]{"2", "1", "+", "3", "*"}));
        System.err.println(solution28.evalRPNByArray(new String[]{"2", "1", "+", "3", "*"}));
    }

}
