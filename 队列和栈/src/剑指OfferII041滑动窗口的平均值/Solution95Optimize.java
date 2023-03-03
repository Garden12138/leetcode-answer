package 剑指OfferII041滑动窗口的平均值;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 给定一个整数数据流和一个窗口大小，根据该滑动窗口的大小，计算滑动窗口里所有数字的平均值。
 * 实现 MovingAverage 类：
 * MovingAverage(int size) 用窗口大小 size 初始化对象。
 * double next(int val)成员函数 next每次调用的时候都会往滑动窗口增加一个整数，请计算并返回数据流中最后 size 个值的移动平均值，即滑动窗口里所有数字的平均值。
 *
 * 示例：
 * 输入：
 * inputs = ["MovingAverage", "next", "next", "next", "next"]
 * inputs = [[3], [1], [10], [3], [5]]
 * 输出：
 * [null, 1.0, 5.5, 4.66667, 6.0]
 *
 * 解释：
 * MovingAverage movingAverage = new MovingAverage(3);
 * movingAverage.next(1); // 返回 1.0 = 1 / 1
 * movingAverage.next(10); // 返回 5.5 = (1 + 10) / 2
 * movingAverage.next(3); // 返回 4.66667 = (1 + 10 + 3) / 3
 * movingAverage.next(5); // 返回 6.0 = (10 + 3 + 5) / 3
 *
 * 提示：
 * 1 <= size <= 1000
 * -105 <= val <= 105
 * 最多调用 next 方法 104 次
 *
 * 优化版本：使用滚动数组的解题思路，通过维护的当前元素数量与数组容量大小的取余运算可得出当前元素下表位置。
 *
 * @author Garden
 * @date: 2023/3/2 21:29
 */
public class Solution95Optimize {
    private int[] arr;
    private int sum; // 当前滑窗所有元素之和
    private int elementSize; // 当前元素数量

    /**
     * Your MovingAverage object will be instantiated and called as such:
     * MovingAverage obj = new MovingAverage(size);
     * double param_1 = obj.next(val);
     */

    /** Initialize your data structure here. */
    public Solution95Optimize(int size) {
        arr = new int[size];
    }

    public double next(int val) {
        elementSize++;
        sum += val;
        // 计算当前元素下标位置
        int index = (elementSize - 1) % arr.length;
        // 若加入元素后当前元素数量大于数组容量则当前元素之和需减去当前元素值
        if (elementSize > arr.length) {
            sum -= arr[index];
        }
        // 插入新元素
        arr[index] = val;
        // 计算平均值返回
        return (double) sum / (elementSize > arr.length ? arr.length : elementSize);
    }

}
