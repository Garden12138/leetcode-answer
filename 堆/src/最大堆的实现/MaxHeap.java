package 最大堆的实现;

/**
 * 最大堆的特点：
 * - 完全二叉树
 * - 所有节点值大于等于其子节点值
 * 最大堆的操作：
 * - 插入堆元素
 * - 删除堆顶元素
 * - 获取堆顶元素操作
 * Created by Garden on 3/24/21 9:17 PM
 */
public class MaxHeap {

    // 最大堆数组，使用数组存储完全二叉树
    private int[] maxHeapArr;
    // 最大堆数组长度
    private int maxHeapArrSize;
    // 最大堆元素实际个数
    private int maxHeapElementSize = 0;

    // 构建初始化
    public MaxHeap(int maxHeapArrSize) {
        this.maxHeapArrSize = maxHeapArrSize;
        // 索引位置0不使用，方便父子节点索引位置计算（父节点n -> 左子节点2n 右子节点2n + 1，子节点n -> 父节点n/2）
        this.maxHeapArr = new int[this.maxHeapArrSize + 1];
        this.maxHeapArr[0] = 0;
    }

    // 插入堆元素
    public void push(int e) {
        // 判断堆容量
        this.maxHeapElementSize++;
        if (this.maxHeapElementSize > this.maxHeapArrSize) {
            System.out.println("堆容量不足");
            this.maxHeapElementSize--;
            return;
        }
        // 插入堆元素
        this.maxHeapArr[this.maxHeapElementSize] = e;
        // 保证所有节点值大于等于其子节点值
        int currElementIndex = this.maxHeapElementSize;
        int parentElementIndex = currElementIndex / 2;
        while (this.maxHeapArr[currElementIndex] > this.maxHeapArr[parentElementIndex] && currElementIndex > 1) {
            int tmp = this.maxHeapArr[parentElementIndex];
            this.maxHeapArr[parentElementIndex] = this.maxHeapArr[currElementIndex];
            this.maxHeapArr[currElementIndex] = tmp;
            currElementIndex = parentElementIndex;
            parentElementIndex = currElementIndex / 2;
        }
    }

    // 删除堆顶元素
    public int pop() {
        // 判断堆是否为空
        if (this.maxHeapElementSize < 1) {
            System.out.println("堆为空");
            return Integer.MIN_VALUE;
        }else {
            // 删除栈顶元素
            int topElement = this.maxHeapArr[1];
            // 将最后一位元素放置堆顶
            this.maxHeapArr[1] = this.maxHeapArr[this.maxHeapElementSize];
            this.maxHeapElementSize--;
            // 保证所有节点值大于等于其子节点值[叶子节点除外]
            int currElementIndex = 1;
            while (currElementIndex < this.maxHeapElementSize && currElementIndex <= (this.maxHeapElementSize/2)) {
                int leftElementIndex = currElementIndex * 2;
                int rightElementIndex = currElementIndex * 2 + 1;
                if (this.maxHeapArr[currElementIndex] < this.maxHeapArr[leftElementIndex]
                        || this.maxHeapArr[currElementIndex] < this.maxHeapArr[rightElementIndex]) {
                    if (this.maxHeapArr[leftElementIndex]  > this.maxHeapArr[rightElementIndex]) {
                        int tmp = this.maxHeapArr[currElementIndex];
                        this.maxHeapArr[currElementIndex] = this.maxHeapArr[leftElementIndex];
                        this.maxHeapArr[leftElementIndex] = tmp;
                        currElementIndex = leftElementIndex;
                    }else {
                        int tmp = this.maxHeapArr[currElementIndex];
                        this.maxHeapArr[currElementIndex] = this.maxHeapArr[rightElementIndex];
                        this.maxHeapArr[rightElementIndex] = tmp;
                        currElementIndex = rightElementIndex;
                    }
                }else {
                    break;
                }
            }
            return topElement;
        }
    }

    // 获取堆顶元素
    public int peek() {
        return this.maxHeapArr[1];
    }

    public String toString() {
        if (this.maxHeapElementSize == 0) {
            return "No element!";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (int i = 1; i <= this.maxHeapElementSize; i++) {
                sb.append(this.maxHeapArr[i]);
                sb.append(',');
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(']');
            return sb.toString();
        }
    }

    // 测试用例
    public static void main(String[] args) {
        MaxHeap maxheap = new MaxHeap(5);
        // 插入堆元素
        maxheap.push(1);
        maxheap.push(2);
        maxheap.push(3);
        maxheap.push(4);
        maxheap.push(5);
        System.out.println(maxheap.toString());
        // 删除堆顶元素
        maxheap.pop();
        System.out.println(maxheap.toString());
        // 获取堆顶元素
        System.out.println(maxheap.peek());
    }

}
