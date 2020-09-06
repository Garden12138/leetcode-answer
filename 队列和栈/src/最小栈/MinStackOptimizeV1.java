package 最小栈;

import java.util.Stack;

/**
 * 优化版本v1
 * 1.使用变量存储当前最小元素值，历史最小值元素存储于原栈中
 * Created by Garden on 2020/9/1.
 */
public class MinStackOptimizeV1 {

    private Stack<Integer> stack;
    private int min;

    /** initialize your data structure here. */
    public MinStackOptimizeV1() {
        this.stack = new Stack<>();
        this.min = Integer.MAX_VALUE;
    }

    public void push(int x) {
        //入栈前判断入栈元素是否小于等于最小值
        // 若是则最小值入栈，当前元素入栈，最小值修改为当前元素值
        // 若否则直接入栈
        if (x <= this.min) {
            this.stack.push(this.min);
            this.min = x;
        }
        this.stack.push(x);
    }

    public void pop() {
        //出栈，判断出栈元素是否等于最小值
        // 若是则继续出栈，最小值修改为出栈元素值
        // 若否则不作处理
        Integer outStackElement = this.stack.pop();
        if (outStackElement.intValue() == this.min){
            this.min = this.stack.pop().intValue();
        }
    }

    public int top() {
        return this.stack.peek();
    }

    public int getMin() {
        return this.min;
    }


}
