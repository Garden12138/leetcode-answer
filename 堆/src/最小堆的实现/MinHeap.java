package 最小堆的实现;

/**
 * 最小堆的特点：
 * - 完全二叉树
 * - 所有节点值小于等于其子节点值
 * 最小堆的操作：
 * - 插入堆元素
 * - 删除堆顶元素
 * - 获取堆顶元素操作
 * Created by Garden on 3/24/21 9:17 PM
 */
public class MinHeap {

    // 最小堆数组，使用数组存储完全二叉树
    private int[] minHeapArr;
    // 最小堆数组长度
    private int minHeapArrSize;
    // 最小堆元素实际个数
    private int minHeapElementSize = 0;

    // 构建初始化
    public MinHeap(int minHeapArrSize) {
        this.minHeapArrSize = minHeapArrSize;
        // 索引位置0不使用，方便父子节点索引位置计算（父节点n -> 左子节点2n 右子节点2n + 1，子节点n -> 父节点n/2）
        this.minHeapArr = new int[this.minHeapArrSize + 1];
        this.minHeapArr[0] = 0;
    }

    // 插入堆元素
    public void push(int e) {
        // 判断堆容量
        this.minHeapElementSize++;
        if (this.minHeapElementSize > this.minHeapArrSize) {
            System.out.println("堆容量不足");
            this.minHeapElementSize--;
            return;
        }
        // 插入堆元素
        this.minHeapArr[this.minHeapElementSize] = e;
        // 保证所有节点值小于等于其子节点值
        int currElementIndex = this.minHeapElementSize;
        int parentElementIndex = currElementIndex / 2;
        while (this.minHeapArr[currElementIndex] < this.minHeapArr[parentElementIndex] && currElementIndex > 1) {
            int tmp = this.minHeapArr[parentElementIndex];
            this.minHeapArr[parentElementIndex] = this.minHeapArr[currElementIndex];
            this.minHeapArr[currElementIndex] = tmp;
            currElementIndex = parentElementIndex;
            parentElementIndex = currElementIndex / 2;
        }
    }

    // 删除堆顶元素
    public int pop() {
        // 判断堆是否为空
        if (this.minHeapElementSize < 1) {
            System.out.println("堆为空");
            return Integer.MIN_VALUE;
        }else {
            // 删除栈顶元素
            int topElement = this.minHeapArr[1];
            // 将最后一位元素放置堆顶
            this.minHeapArr[1] = this.minHeapArr[this.minHeapElementSize];
            this.minHeapElementSize--;
            // 保证所有节点值小于等于其子节点值[叶子节点除外]
            int currElementIndex = 1;
            while (currElementIndex < this.minHeapElementSize && currElementIndex <= (this.minHeapElementSize/2)) {
                int leftElementIndex = currElementIndex * 2;
                int rightElementIndex = currElementIndex * 2 + 1;
                if (this.minHeapArr[currElementIndex] > this.minHeapArr[leftElementIndex]
                        || this.minHeapArr[currElementIndex] > this.minHeapArr[rightElementIndex]) {
                    if (this.minHeapArr[leftElementIndex]  < this.minHeapArr[rightElementIndex]) {
                        int tmp = this.minHeapArr[currElementIndex];
                        this.minHeapArr[currElementIndex] = this.minHeapArr[leftElementIndex];
                        this.minHeapArr[leftElementIndex] = tmp;
                        currElementIndex = leftElementIndex;
                    }else {
                        int tmp = this.minHeapArr[currElementIndex];
                        this.minHeapArr[currElementIndex] = this.minHeapArr[rightElementIndex];
                        this.minHeapArr[rightElementIndex] = tmp;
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
        return this.minHeapArr[1];
    }

    public String toString() {
        if (this.minHeapElementSize == 0) {
            return "No element!";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (int i = 1; i <= this.minHeapElementSize; i++) {
                sb.append(this.minHeapArr[i]);
                sb.append(',');
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(']');
            return sb.toString();
        }
    }

    // 测试用例
    public static void main(String[] args) {
        MinHeap maxheap = new MinHeap(5);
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
