package 剑指Offer30包含min函数的栈;

import java.util.Stack;

/**
 * 定义栈的数据结构，请在该类型中实现一个能够得到栈的最小元素的 min 函数在该栈中，调用 min、push 及 pop 的时间复杂度都是 O(1)
 *
 * 示例：
 * MinStack minStack = new MinStack();
 * minStack.push(-2);
 * minStack.push(0);
 * minStack.push(-3);
 * minStack.min();   --> 返回 -3.
 * minStack.pop();
 * minStack.top();      --> 返回 0.
 * minStack.min();   --> 返回 -2.
 *
 * 提示：
 * 各函数的调用总次数不超过 20000 次
 *
 * @author Garden
 * @date: 2023/3/6 21:34
 */
public class Solution97 {

    private Stack<Long> stack; // 保存的是输入值与最小值的差值
    private long min; // 当前最小值

    /**
     * Your MinStack object will be instantiated and called as such:
     * MinStack obj = new MinStack();
     * obj.push(x);
     * obj.pop();
     * int param_3 = obj.top();
     * int param_4 = obj.min();
     */


    /** initialize your data structure here. */
    public Solution97() {
        stack = new Stack<>();
    }

    public void push(int x) {
        // 栈空初始化
        if (stack.isEmpty()) {
            stack.push(0L);
            min = (long) x;
        } else {
            stack.push((long) x - min);
            min = Math.min(x, min);
        }
    }

    public void pop() {
        // 若出栈的是最小值即栈顶小于0，则需更新当前最小值
        if (stack.peek() < 0) {
            min = min - stack.pop();
            return;
        }
        stack.pop();
    }

    public int top() {
        // 若栈顶大于0则栈顶不是最小值，栈顶 = 最小值 + 差值，反之，最小值为栈顶
        if (stack.peek() > 0) {
            return Math.toIntExact(min + stack.peek());
        } else {
            return Math.toIntExact(min);
        }
    }

    public int min() {
        return Math.toIntExact(min);
    }

}
