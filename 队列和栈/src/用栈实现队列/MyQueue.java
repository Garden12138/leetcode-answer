package 用栈实现队列;

import java.util.Stack;

/**
 *
 * 使用栈实现队列的下列操作：
 *
 * push(x) -- 将一个元素放入队列的尾部。
 * pop() -- 从队列首部移除元素。
 * peek() -- 返回队列首部的元素。
 * empty() -- 返回队列是否为空。
 *
 * 示例：
 * MyQueue queue = new MyQueue();
 *
 * queue.push(1);
 * queue.push(2);
 * queue.peek();  // 返回 1
 * queue.pop();   // 返回 1
 * queue.empty(); // 返回 false
 *
 * Created by Garden on 2020-09-13 11:53
 */
public class MyQueue {

    //入栈元素栈
    private Stack<Integer> pushStack;
    //出栈元素栈
    private Stack<Integer> popStack;

    /** Initialize your data structure here. */
    public MyQueue() {
        this.pushStack = new Stack<>();
        this.popStack = new Stack<>();
    }

    /** Push element x to the back of queue. */
    public void push(int x) {
        this.pushStack.push(x);
    }

    /** Removes the element from in front of queue and returns that element. */
    public int pop() {
        if (this.popStack.isEmpty()) {
            while (!this.pushStack.isEmpty()) {
                this.popStack.push(this.pushStack.pop());
            }
        }
        return this.popStack.pop();
    }

    /** Get the front element. */
    public int peek() {
        if (this.popStack.isEmpty()) {
            while (!this.pushStack.isEmpty()) {
                this.popStack.push(this.pushStack.pop());
            }
        }
        return this.popStack.peek();
    }

    /** Returns whether the queue is empty. */
    public boolean empty() {
        return this.pushStack.isEmpty() && this.popStack.isEmpty();
    }

}
