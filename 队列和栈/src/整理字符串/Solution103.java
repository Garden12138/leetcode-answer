package 整理字符串;

import java.util.Stack;

/**
 *
 * 给你一个由大小写英文字母组成的字符串 s 。
 *
 * 一个整理好的字符串中，两个相邻字符 s[i] 和 s[i+1]，其中 0<= i <= s.length-2 ，要满足如下条件:
 *
 *     若 s[i] 是小写字符，则 s[i+1] 不可以是相同的大写字符。
 *     若 s[i] 是大写字符，则 s[i+1] 不可以是相同的小写字符。
 *
 * 请你将字符串整理好，每次你都可以从字符串中选出满足上述条件的 两个相邻 字符并删除，直到字符串整理好为止。
 *
 * 请返回整理好的 字符串 。题目保证在给出的约束条件下，测试样例对应的答案是唯一的。
 *
 * 注意：空字符串也属于整理好的字符串，尽管其中没有任何字符。
 *
 * 示例1；
 * 输入：s = "leEeetcode"
 * 输出："leetcode"
 * 解释：无论你第一次选的是 i = 1 还是 i = 2，都会使 "leEeetcode" 缩减为 "leetcode" 。
 *
 * 示例2；
 * 输入：s = "abBAcC"
 * 输出：""
 * 解释：存在多种不同情况，但所有的情况都会导致相同的结果。例如：
 * "abBAcC" --> "aAcC" --> "cC" --> ""
 * "abBAcC" --> "abBA" --> "aA" --> ""
 *
 * 示例3；
 * 输入：s = "s"
 * 输出："s"
 *
 * 提示：
 * 1 <= s.length <= 100
 * s 只包含小写和大写英文字母
 *
 *
 * @author Garden
 * @date: 2023/3/12 15:18
 */
public class Solution103 {

    public String makeGood(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!stack.isEmpty() && Math.abs(stack.peek() - c) == 32) {
                stack.pop();
            } else {
                stack.push(c);
            }
        }
        StringBuffer sb = new StringBuffer();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        Solution103 solution103 = new Solution103();
        System.out.println("示例1：" + solution103.makeGood("leEeetcode"));
        System.out.println("示例2：" + solution103.makeGood("abBAcC"));
        System.out.println("示例3：" + solution103.makeGood("s"));
    }

}
