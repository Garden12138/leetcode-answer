package 每日温度;

import java.util.Stack;

/**
 * 请根据每日气温列表，重新生成一个列表。对应位置的输出为：要想观测到更高的气温，至少需要等待的天数。如果气温在这之后都不会升高，请在该位置用 0 来代替。
 * 例如，给定一个列表 temperatures = [73, 74, 75, 71, 69, 72, 76, 73]，你的输出应该是 [1, 1, 4, 2, 1, 1, 0, 0]。
 * 提示：气温 列表长度的范围是 [1, 30000]。每个气温的值的均为华氏度，都是在 [30, 100] 范围内的整数。
 *
 * Created by Garden on 2020-09-03 20:57
 */
public class Solution27 {

    public int[] dailyTemperatures(int[] T) {
        //构建存储气温列表下标的栈，遍历数组，
        // 若栈空或栈顶元素代表的气温大于等于当前下标代表的气温，则入栈
        // 若栈顶元素代表的气温小于当前下标代表的气温，则出栈并计算天数（当前下标 - 栈顶元素下标，当前下标始终大于栈顶元素下标）

        //高温等待天数数组
        int[] days = new int[T.length];
        //辅助栈，存储低温度下标
        Stack<Integer> stack = new Stack<>();

        //遍历数组
        for (int i = 0; i < T.length; i++) {
            while (!stack.isEmpty() && T[i] > T[stack.peek()]) {
                int top = stack.pop();
                days[top] = i - top;
            }
            stack.push(i);
        }
        return days;
    }

    public static void main(String[] args) {
        Solution27 solution27 = new Solution27();
        int[] days = solution27.dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73});
        for (int day : days) {
            System.err.print(day + " ");
        }
        System.err.println();
    }

}
