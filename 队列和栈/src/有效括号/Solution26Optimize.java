package 有效括号;

import java.util.Stack;

/**
 * 优化版本
 * Created by Garden on 2020/9/2.
 */
public class Solution26Optimize {

    //数组模拟栈实现
    public boolean isValidByArray(String s) {
        if (s.isEmpty()) {
            return true;
        }
        char[] arr = new char[s.length()];
        int index = -1;
        for (char e : s.toCharArray()) {
            if ('(' == e) {
                arr[++index] = ')';
            }
            else if ('{' == e) {
                arr[++index] = '}';
            }
            else if ('[' == e) {
                arr[++index] = ']';
            }
            else if (index < 0 || arr[index--] != e) {
                return false;
            }
        }
        return index < 0 ? true : false;
    }

    public static void main(String[] args) {
        Solution26Optimize solution26 = new Solution26Optimize();
        System.err.println(solution26.isValidByArray("{[]}"));
    }

}


