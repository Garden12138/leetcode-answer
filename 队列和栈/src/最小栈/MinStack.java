package 最小栈;

import java.util.Stack;

/**
 * 设计一个支持 push ，pop ，top 操作，并能在常数时间内检索到最小元素的栈。
 * push(x) —— 将元素 x 推入栈中。
 * pop() —— 删除栈顶的元素。
 * top() —— 获取栈顶元素。
 * getMin() —— 检索栈中的最小元素。
 *
 * 示例：
 * 输入：
 * ["MinStack","push","push","push","getMin","pop","top","getMin"]
 * [[],[-2],[0],[-3],[],[],[],[]]
 * 输出：
 * [null,null,null,null,-3,null,0,-2]
 * 解释：
 * MinStack minStack = new MinStack();
 * minStack.push(-2);
 * minStack.push(0);
 * minStack.push(-3);
 * minStack.getMin();   --> 返回 -3.
 * minStack.pop();
 * minStack.top();      --> 返回 0.
 * minStack.getMin();   --> 返回 -2.
 *
 * Created by Garden on 2020/9/1.
 */
public class MinStack {

    private Stack<Integer> stack;
    private Stack<Integer> minStack;

    /** initialize your data structure here. */
    public MinStack() {
        this.stack = new Stack<>();
        this.minStack = new Stack<>();
    }

    public void push(int x) {
        this.stack.push(x);
        if (this.minStack.isEmpty() || x <= this.minStack.peek()) {
            this.minStack.push(x);
        }
    }

    public void pop() {
        if (!this.stack.isEmpty()) {
            Integer outStackElement = this.stack.pop();
            if (outStackElement.equals(this.minStack.peek())){
                this.minStack.pop();
            }
        }
    }

    public int top() {
        if (!this.stack.isEmpty()) {
            return this.stack.peek();
        }
        return Integer.parseInt(null);
    }

    public int getMin() {
        if (!this.minStack.isEmpty()) {
            return this.minStack.peek();
        }
        return Integer.parseInt(null);
    }


}
