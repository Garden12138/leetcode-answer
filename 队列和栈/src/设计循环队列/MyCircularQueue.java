package 设计循环队列;

import java.util.ArrayList;
import java.util.List;

/**
 * 设计你的循环队列实现。 循环队列是一种线性数据结构，其操作表现基于 FIFO（先进先出）原则并且队尾被连接在队首之后以形成一个循环。它也被称为“环形缓冲器”。
 * 循环队列的一个好处是我们可以利用这个队列之前用过的空间。在一个普通队列里，一旦一个队列满了，我们就不能插入下一个元素，即使在队列前面仍有空间。但是使用循环队列，我们能使用这些空间去存储新的值。
 * 你的实现应该支持如下操作：
 * MyCircularQueue(k): 构造器，设置队列长度为 k 。
 * Front: 从队首获取元素。如果队列为空，返回 -1 。
 * Rear: 获取队尾元素。如果队列为空，返回 -1 。
 * enQueue(value): 向循环队列插入一个元素。如果成功插入则返回真。
 * deQueue(): 从循环队列中删除一个元素。如果成功删除则返回真。
 * isEmpty(): 检查循环队列是否为空。
 * isFull(): 检查循环队列是否已满。
 *
 * 示例：
 * MyCircularQueue circularQueue = new MyCircularQueue(3); // 设置长度为 3
 * circularQueue.enQueue(1);  // 返回 true
 * circularQueue.enQueue(2);  // 返回 true
 * circularQueue.enQueue(3);  // 返回 true
 * circularQueue.enQueue(4);  // 返回 false，队列已满
 * circularQueue.Rear();  // 返回 3
 * circularQueue.isFull();  // 返回 true
 * circularQueue.deQueue();  // 返回 true
 * circularQueue.enQueue(4);  // 返回 true
 * circularQueue.Rear();  // 返回 4
 *
 * Created by Garden on 2020/8/26.
 */
public class MyCircularQueue {

    /**
     * 队列存储结构
     */
    private int[] queue;
    /**
     * 队首索引 队尾tail = (head + (count - 1)) % queue.length
     */
    private int head;
    /**
     * 队列长度
     */
    private int count;

    /** Initialize your data structure here. Set the size of the queue to be k. */
    public MyCircularQueue(int k) {
        this.queue = new int[k];
        this.head = 0;
        this.count = 0;
    }

    /** Insert an element into the circular queue. Return true if the operation is successful. */
    public boolean enQueue(int value) {
        //队满，入队失败
        if (isFull()){
            return false;
        }
        //队尾后一位入队，队列长度递增
        this.queue[(this.head + (this.count)) % this.queue.length] = value;
        this.count++;
        return true;
    }

    /** Delete an element from the circular queue. Return true if the operation is successful. */
    public boolean deQueue() {
        //队空，出队失败
        if (isEmpty()){
            return false;
        }
        //移动队首位置，队列长度递减
        this.head = (this.head + 1) % this.queue.length;
        this.count--;
        return true;
    }

    /** Get the front item from the queue. */
    public int Front() {
        //队空，返回-1
        if (isEmpty()){
            return -1;
        }
        //返回队首
        return this.queue[this.head];
    }

    /** Get the last item from the queue. */
    public int Rear() {
        //队空，返回-1
        if (isEmpty()){
            return -1;
        }
        //返回队尾
        return this.queue[(this.head + (this.count - 1)) % this.queue.length];
    }

    /** Checks whether the circular queue is empty or not. */
    public boolean isEmpty() {
        //当队列长度等于零时，队空
        return this.count == 0;
    }

    /** Checks whether the circular queue is full or not. */
    public boolean isFull() {
        //当队列长度等于存储容量时，队满
        return this.count == this.queue.length;
    }

    public static void main(String[] args) {
        MyCircularQueue myCircularQueue = new MyCircularQueue(3);
        System.err.println(myCircularQueue.enQueue(1));
        System.err.println(myCircularQueue.enQueue(2));
        System.err.println(myCircularQueue.enQueue(3));
        System.err.println(myCircularQueue.enQueue(4));
        System.err.println(myCircularQueue.Rear());
        System.err.println(myCircularQueue.isFull());
        System.err.println(myCircularQueue.deQueue());
        System.err.println(myCircularQueue.enQueue(4));
        System.err.println(myCircularQueue.Rear());
    }

}
