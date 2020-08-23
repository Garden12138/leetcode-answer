package 寻找旋转排序数组中的最小值;

/**
 * 假设按照升序排序的数组在预先未知的某个点上进行了旋转。
 * ( 例如，数组 [0,1,2,4,5,6,7] 可能变为 [4,5,6,7,0,1,2] )。
 * 请找出其中最小的元素。
 * 你可以假设数组中不存在重复元素。
 *
 * 示例1：
 * 输入: [3,4,5,1,2]
 * 输出: 1
 *
 * 示例2：
 * 输入: [4,5,6,7,0,1,2]
 * 输出: 0
 *
 * Created by Garden on 2020-08-23 09:47
 */
public class Solution19 {

    public int findMin(int[] nums) {
        //设数组最后一位元素为最大值，向前遍历，若当前大于最大值，则当前后一位为最小元素【升序不重复数组特点】
        int max = nums[nums.length - 1];
        for (int j = nums.length - 2; j >= 0; j--) {
            if (nums[j] > max) {
                return nums[j + 1];
            }
        }
        return nums[0];
    }

    public static void main(String[] args) {
        Solution19 solution19 = new Solution19();
        System.err.println(solution19.findMin(new int[]{2,1}));
    }

}
