package 移动零;

/**
 * 给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序
 *
 * 示例：
 * 输入: [0,1,0,3,12]
 * 输出: [1,3,12,0,0]
 *
 * Created by Garden on 2020/8/25.
 */
public class Solution22 {

    public void moveZeroes(int[] nums) {
        //判空
        if(nums.length == 0) {
            return;
        }
        //使用快慢指针循环变量，快指针每次移动一位，当指向元素为非零时，保存元素至慢指针指向位置，慢指针移动一位
        int fastpoint = 0,slowpoint = 0;
        while (fastpoint < nums.length) {
            if (nums[fastpoint] != 0) {
                nums[slowpoint++] = nums[fastpoint];
            }
            fastpoint++;
        }
        //慢指针指向位置至数组结尾赋值零
        while (slowpoint < nums.length) {
            nums[slowpoint++] = 0;
        }
    }

    public static void main(String[] args) {
        Solution22 solution22 = new Solution22();
        int[] nums = new int[]{0,1,0,3,12};
        solution22.moveZeroes(nums);
        for (int e : nums) {
            System.err.print(e + " ");
        }

    }

}
