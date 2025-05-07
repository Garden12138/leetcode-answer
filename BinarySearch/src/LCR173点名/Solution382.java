package LCR173点名;

/**
 * 某班级 n 位同学的学号为 0 ~ n-1。点名结果记录于升序数组 records。假定仅有一位同学缺席，请返回他的学号。
 * <p>
 * 示例1:
 * 输入：records = [0,1,2,3,5]
 * 输出：4
 * <p>
 * 示例2:
 * 输入：records = [0, 1, 2, 3, 4, 5, 6, 8]
 * 输出：7
 * <p>
 * 提示：
 * 1 <= records.length <= 10000
 *
 * @author cengjiada
 * @date 2025/5/7
 * @description
 */
public class Solution382 {

    public int takeAttendance(int[] records) {
        int left = 0;
        int right = records.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (mid == records[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

}
