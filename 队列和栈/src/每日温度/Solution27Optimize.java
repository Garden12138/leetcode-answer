package 每日温度;

import java.util.Stack;

/**
 * 优化版本
 * Created by Garden on 2020-09-03 20:57
 */
public class Solution27Optimize {

    //数组模拟栈实现
    public int[] dailyTemperaturesByArray(int[] T) {

        //高温等待天数数组
        int[] days = new int[T.length];
        //辅助数组，存储低温度下标
        int[] arr = new int[T.length];
        int index  = -1;

        //遍历数组
        for (int i = 0; i < T.length; i++) {
            while (index >= 0 && T[i] > T[arr[index]]) {
                int top = arr[index--];
                days[top] = i - top;
            }
            arr[++index] = i;
        }
        return days;
    }

    public static void main(String[] args) {
        Solution27Optimize solution27 = new Solution27Optimize();
        int[] days = solution27.dailyTemperaturesByArray(new int[]{73, 74, 75, 71, 69, 72, 76, 73});
        for (int day : days) {
            System.err.print(day + " ");
        }
        System.err.println();
    }

}
